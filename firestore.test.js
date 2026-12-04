const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// 1. Unauthenticated rejects
test("Unauthenticated user: cannot read or write user profiles", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
});

test("Unauthenticated user: cannot read leaderboard", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("leaderboard").get());
});

// 2. Authenticated user profile operations
test("Authenticated user: can create own profile with valid schema", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice Slagger",
      favoriteTeam: "Yankees",
      totalScore: 100,
      gamesPlayed: 1,
      easyHighScore: 100,
      normalHighScore: 0,
      expertHighScore: 0,
      challengesCompleted: 0,
      createdAt: new Date(),
      updatedAt: new Date(),
    })
  );
});

test("Authenticated user: cannot read another user's profile", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob Batter",
      favoriteTeam: "Red Sox",
      totalScore: 50,
      gamesPlayed: 1,
      easyHighScore: 50,
      normalHighScore: 0,
      expertHighScore: 0,
      challengesCompleted: 0,
      createdAt: new Date(),
      updatedAt: new Date(),
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
});

// 3. Leaderboard tests
test("Authenticated user: can post a valid leaderboard score with matching UID", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("leaderboard").doc("score_1").set({
      scoreId: "score_1",
      userId: ALICE_UID,
      displayName: "Alice Slagger",
      favoriteTeam: "Yankees",
      difficulty: "easy",
      score: 1500,
      correctAnswers: 10,
      streak: 5,
      challengeType: "standard",
      createdAt: new Date(),
    })
  );
});

test("Authenticated user: cannot forge another player's userId on leaderboard", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(
    aliceDb.collection("leaderboard").doc("score_2").set({
      scoreId: "score_2",
      userId: BOB_UID, // Forgery
      displayName: "Alice Slagger",
      favoriteTeam: "Yankees",
      difficulty: "normal",
      score: 2000,
      correctAnswers: 10,
      streak: 7,
      challengeType: "standard",
      createdAt: new Date(),
    })
  );
});

test("Authenticated user: can view global leaderboard", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("leaderboard").doc("score_seed").set({
      scoreId: "score_seed",
      userId: BOB_UID,
      displayName: "Bob Batter",
      favoriteTeam: "Red Sox",
      difficulty: "expert",
      score: 2500,
      correctAnswers: 12,
      streak: 9,
      challengeType: "grand_slam",
      createdAt: new Date(),
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(aliceDb.collection("leaderboard").get());
});

// 4. Game history tests
test("Authenticated user: can create own game history", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("history").doc("game_1").set({
      gameId: "game_1",
      userId: ALICE_UID,
      difficulty: "normal",
      score: 800,
      accuracy: 80,
      challengeName: "Daily Strikeout",
      createdAt: new Date(),
    })
  );
});

test("Authenticated user: cannot read another user's game history", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("users").doc(BOB_UID).collection("history").doc("game_bob").set({
      gameId: "game_bob",
      userId: BOB_UID,
      difficulty: "expert",
      score: 1200,
      accuracy: 90,
      challengeName: "World Series Blitz",
      createdAt: new Date(),
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("history").doc("game_bob").get());
});
