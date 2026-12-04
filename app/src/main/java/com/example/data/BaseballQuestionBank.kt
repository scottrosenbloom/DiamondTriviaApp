package com.example.data

import com.example.model.Difficulty
import com.example.model.TriviaQuestion

object BaseballQuestionBank {

    val curatedQuestions: List<TriviaQuestion> = listOf(
        // ==================== EASY (ROOKIE) ====================
        TriviaQuestion(
            id = "easy_001",
            question = "How many strikes does a batter get before striking out?",
            options = listOf("2", "3", "4", "5"),
            correctIndex = 1,
            explanation = "Under official Major League Baseball rules, a batter is called out after three strikes.",
            difficulty = Difficulty.EASY,
            category = "Rules & Basics",
            funFact = "The three-strike rule has been part of baseball since the Knickerbocker Rules in 1845."
        ),
        TriviaQuestion(
            id = "easy_002",
            question = "Which legendary slugger was known as 'The Sultan of Swat' and 'The Bambino'?",
            options = listOf("Lou Gehrig", "Babe Ruth", "Ty Cobb", "Ted Williams"),
            correctIndex = 1,
            explanation = "Babe Ruth earned the nicknames 'The Sultan of Swat' and 'The Bambino' during his legendary career with the Yankees and Red Sox.",
            difficulty = Difficulty.EASY,
            category = "Legends",
            funFact = "Babe Ruth originally started his Major League career as a star left-handed pitcher for Boston."
        ),
        TriviaQuestion(
            id = "easy_003",
            question = "In 2024, who became the first player in MLB history to hit 50 home runs and steal 50 bases in a single season?",
            options = listOf("Aaron Judge", "Shohei Ohtani", "Ronald Acuña Jr.", "Mookie Betts"),
            correctIndex = 1,
            explanation = "Shohei Ohtani inaugurated the historic 50-50 club in September 2024 with the Los Angeles Dodgers.",
            difficulty = Difficulty.EASY,
            category = "Modern Stars",
            funFact = "Ohtani reached 50-50 in a legendary 6-for-6 game with 3 home runs and 10 RBIs in Miami."
        ),
        TriviaQuestion(
            id = "easy_004",
            question = "How many innings are played in a standard regulation MLB game (excluding extra innings)?",
            options = listOf("7", "8", "9", "10"),
            correctIndex = 2,
            explanation = "A standard regulation baseball game consists of nine innings, divided into top and bottom halves.",
            difficulty = Difficulty.EASY,
            category = "Rules & Basics",
            funFact = "If the home team is ahead after the top of the 9th inning, the bottom of the 9th is skipped."
        ),
        TriviaQuestion(
            id = "easy_005",
            question = "Which MLB franchise plays its home games at historic Fenway Park?",
            options = listOf("New York Yankees", "Boston Red Sox", "Chicago Cubs", "Philadelphia Phillies"),
            correctIndex = 1,
            explanation = "Fenway Park in Boston, Massachusetts, has been the home of the Boston Red Sox since opening in 1912.",
            difficulty = Difficulty.EASY,
            category = "Ballparks",
            funFact = "Fenway Park is the oldest active ballpark in Major League Baseball."
        ),
        TriviaQuestion(
            id = "easy_006",
            question = "What is the green wall in left field at Fenway Park affectionately called?",
            options = listOf("The Green Monster", "The Big Green Wall", "The Fenway Fence", "The Boston Barrier"),
            correctIndex = 0,
            explanation = "The 37-foot-2-inch left-field wall at Fenway Park is famous worldwide as 'The Green Monster'.",
            difficulty = Difficulty.EASY,
            category = "Ballparks",
            funFact = "The wall was originally covered with tin over wood before being painted solid green in 1947."
        ),
        TriviaQuestion(
            id = "easy_007",
            question = "Which player broke baseball's color barrier when he debuted with the Brooklyn Dodgers in 1947?",
            options = listOf("Satchel Paige", "Willie Mays", "Jackie Robinson", "Hank Aaron"),
            correctIndex = 2,
            explanation = "Jackie Robinson made his historic debut on April 15, 1947, breaking baseball's modern racial barrier.",
            difficulty = Difficulty.EASY,
            category = "History",
            funFact = "Robinson's jersey number 42 was universally retired across all 30 MLB franchises in 1997."
        ),
        TriviaQuestion(
            id = "easy_008",
            question = "What is it called when a batter hits the ball over the outfield fence in fair territory?",
            options = listOf("Triple", "Ground-rule Double", "Home Run", "Sacrifice Fly"),
            correctIndex = 2,
            explanation = "Hitting the ball over the outfield wall in fair territory awards a home run, scoring the batter and all baserunners.",
            difficulty = Difficulty.EASY,
            category = "Rules & Basics",
            funFact = "The highest recorded home run total by a team in a single MLB game is 10."
        ),
        TriviaQuestion(
            id = "easy_009",
            question = "What is a home run hit with the bases loaded called?",
            options = listOf("Full Count Shot", "Grand Slam", "Triple Crown", "Golden Dinger"),
            correctIndex = 1,
            explanation = "A Grand Slam scores four runs: three for the runners on base plus one for the batter.",
            difficulty = Difficulty.EASY,
            category = "Terminology",
            funFact = "Alex Rodriguez holds the all-time MLB record for the most career grand slams with 25."
        ),
        TriviaQuestion(
            id = "easy_010",
            question = "Which team broke their famous 108-year World Series championship drought in 2016?",
            options = listOf("Boston Red Sox", "Chicago Cubs", "Cleveland Indians", "San Francisco Giants"),
            correctIndex = 1,
            explanation = "The Chicago Cubs won the 2016 World Series in dramatic fashion in 10 innings of Game 7 in Cleveland.",
            difficulty = Difficulty.EASY,
            category = "World Series",
            funFact = "The Cubs had not won a World Series title since 1908 before their 2016 triumph."
        ),
        TriviaQuestion(
            id = "easy_011",
            question = "What song is traditionally sung by the crowd during the seventh-inning stretch?",
            options = listOf("Sweet Caroline", "Take Me Out to the Ball Game", "Centerfield", "Glory Days"),
            correctIndex = 1,
            explanation = "'Take Me Out to the Ball Game', written by Jack Norworth and Albert Von Tilzer in 1908, is baseball's anthem.",
            difficulty = Difficulty.EASY,
            category = "Culture",
            funFact = "Neither Norworth nor Von Tilzer had ever attended a baseball game when they wrote the song."
        ),
        TriviaQuestion(
            id = "easy_012",
            question = "Which position player wears protective gear including a face mask, chest protector, and shin guards?",
            options = listOf("First Baseman", "Shortstop", "Catcher", "Umpire"),
            correctIndex = 2,
            explanation = "The catcher squats behind home plate to receive pitches and wears full protective armor.",
            difficulty = Difficulty.EASY,
            category = "Positions",
            funFact = "Hall of Famer Bill Dickey called catcher's gear 'the tools of ignorance' because you'd have to be crazy to wear them in summer heat."
        ),
        TriviaQuestion(
            id = "easy_013",
            question = "Who holds the record for most career home runs with 762?",
            options = listOf("Hank Aaron", "Barry Bonds", "Babe Ruth", "Alex Rodriguez"),
            correctIndex = 1,
            explanation = "Barry Bonds concluded his career with 762 career home runs, surpassing Hank Aaron's 755 in 2007.",
            difficulty = Difficulty.EASY,
            category = "Records",
            funFact = "Hank Aaron still holds the MLB records for total bases (6,856) and extra-base hits (1,477)."
        ),
        TriviaQuestion(
            id = "easy_014",
            question = "What is the designated distance between home plate and first base?",
            options = listOf("60 feet", "75 feet", "90 feet", "100 feet"),
            correctIndex = 2,
            explanation = "The distance between each base on a regulation Major League baseball diamond is exactly 90 feet.",
            difficulty = Difficulty.EASY,
            category = "Rules & Basics",
            funFact = "The 90-foot distance was established in 1857 and has stood the test of time for over a century and a half."
        ),
        TriviaQuestion(
            id = "easy_015",
            question = "Which player is famous for his streak of 2,632 consecutive games played, earning him the nickname 'The Iron Man'?",
            options = listOf("Lou Gehrig", "Cal Ripken Jr.", "Pete Rose", "Derek Jeter"),
            correctIndex = 1,
            explanation = "Cal Ripken Jr. played in 2,632 consecutive games for the Baltimore Orioles from 1982 to 1998.",
            difficulty = Difficulty.EASY,
            category = "Records",
            funFact = "Ripken passed Lou Gehrig's streak of 2,130 games on September 6, 1995, at Camden Yards."
        ),

        // ==================== NORMAL (ALL-STAR) ====================
        TriviaQuestion(
            id = "norm_001",
            question = "Who was the last Major League batter to finish a full season with a batting average above .400?",
            options = listOf("Tony Gwynn", "Ted Williams", "George Brett", "Rod Carew"),
            correctIndex = 1,
            explanation = "Ted Williams batted .406 for the Boston Red Sox in 1941, famously going 6-for-8 in a doubleheader on the final day.",
            difficulty = Difficulty.NORMAL,
            category = "Batting Legends",
            funFact = "His manager offered to bench Williams on the final day so his average wouldn't drop, but 'Teddy Ballgame' insisted on playing."
        ),
        TriviaQuestion(
            id = "norm_002",
            question = "Who holds the Major League record for the longest hitting streak in consecutive games at 56?",
            options = listOf("Pete Rose", "Ty Cobb", "Joe DiMaggio", "Paul Molitor"),
            correctIndex = 2,
            explanation = "Joe DiMaggio hit safely in 56 straight games for the New York Yankees in 1941, a record that still stands today.",
            difficulty = Difficulty.NORMAL,
            category = "Records",
            funFact = "After the streak ended in Cleveland, DiMaggio immediately started another 16-game hitting streak."
        ),
        TriviaQuestion(
            id = "norm_003",
            question = "Which pitcher holds the all-time career strikeout record with 5,714 strikeouts?",
            options = listOf("Randy Johnson", "Nolan Ryan", "Roger Clemens", "Steve Carlton"),
            correctIndex = 1,
            explanation = "Nolan Ryan struck out 5,714 batters over an astonishing 27-season career.",
            difficulty = Difficulty.NORMAL,
            category = "Pitching",
            funFact = "Ryan also holds the record for most career no-hitters pitched with seven."
        ),
        TriviaQuestion(
            id = "norm_004",
            question = "What is the distance from the pitcher's rubber to the back point of home plate?",
            options = listOf("55 feet", "60 feet 6 inches", "62 feet", "66 feet"),
            correctIndex = 1,
            explanation = "The pitching distance was set to 60 feet 6 inches in 1893 (moved back from 50 feet).",
            difficulty = Difficulty.NORMAL,
            category = "Rules & Field",
            funFact = "Urban legend claims the draftsman misread 60 feet 0 inches as 60' 6\", but it was actually carefully calculated."
        ),
        TriviaQuestion(
            id = "norm_005",
            question = "Who was the first unanimous Hall of Fame inductee in Cooperstown history?",
            options = listOf("Babe Ruth", "Ken Griffey Jr.", "Mariano Rivera", "Greg Maddux"),
            correctIndex = 2,
            explanation = "Yankees legendary closer Mariano Rivera was elected on all 425 ballots (100%) in 2019.",
            difficulty = Difficulty.NORMAL,
            category = "Hall of Fame",
            funFact = "Rivera is MLB's all-time saves leader with 652 regular season saves and an 0.70 postseason ERA."
        ),
        TriviaQuestion(
            id = "norm_006",
            question = "Which team came back from a 3-0 deficit to win the 2004 ALCS, the only team in MLB history to do so in a best-of-seven series?",
            options = listOf("New York Yankees", "Boston Red Sox", "Chicago White Sox", "Houston Astros"),
            correctIndex = 1,
            explanation = "The 2004 Boston Red Sox trailed the Yankees 3 games to 0 before winning four straight to win the ALCS and subsequently the World Series.",
            difficulty = Difficulty.NORMAL,
            category = "Postseason Lore",
            funFact = "Dave Roberts' stolen base in the bottom of the 9th inning of Game 4 ignited the comeback."
        ),
        TriviaQuestion(
            id = "norm_007",
            question = "What did the 'Curse of the Bambino' supposedly afflict upon the Boston Red Sox for 86 years?",
            options = listOf("Never having an MVP winner", "An 86-year World Series championship drought", "Losing all extra-inning games", "Ballpark fires"),
            correctIndex = 1,
            explanation = "The curse was said to begin after owner Harry Frazee sold Babe Ruth to the Yankees in 1919; Boston didn't win another World Series until 2004.",
            difficulty = Difficulty.NORMAL,
            category = "Lore & History",
            funFact = "Boston had won 5 of the first 15 World Series before the Ruth sale."
        ),
        TriviaQuestion(
            id = "norm_008",
            question = "Who is MLB's all-time leader in career hits with 4,256?",
            options = listOf("Ty Cobb", "Pete Rose", "Hank Aaron", "Stan Musial"),
            correctIndex = 1,
            explanation = "Pete Rose collected 4,256 hits over his 24-year career, surpassing Ty Cobb's 4,189 hits in 1985.",
            difficulty = Difficulty.NORMAL,
            category = "Records",
            funFact = "Rose played 3,562 games and had 14,053 at-bats, both all-time Major League records."
        ),
        TriviaQuestion(
            id = "norm_009",
            question = "Which pitch is known for its erratic, unpredictable flutter caused by throwing with minimal to no spin?",
            options = listOf("Slider", "Knuckleball", "Changeup", "Cutter"),
            correctIndex = 1,
            explanation = "A knuckleball is gripped with the fingernails or knuckles, releasing the ball with almost zero spin so air turbulence creates unpredictable break.",
            difficulty = Difficulty.NORMAL,
            category = "Pitching",
            funFact = "Willie Stargell once compared hitting a knuckleball to 'trying to eat soup with a fork'."
        ),
        TriviaQuestion(
            id = "norm_010",
            question = "Who holds the record for most Cy Young Awards won in a career with seven?",
            options = listOf("Greg Maddux", "Randy Johnson", "Roger Clemens", "Clayton Kershaw"),
            correctIndex = 2,
            explanation = "Roger Clemens won seven Cy Young Awards (1986, 1987, 1991, 1997, 1998, 2001, 2004) across both the AL and NL.",
            difficulty = Difficulty.NORMAL,
            category = "Awards",
            funFact = "Randy Johnson is second with five Cy Young Awards, including four consecutive from 1999 to 2002."
        ),
        TriviaQuestion(
            id = "norm_011",
            question = "What is a 'Perfect Game' in Major League Baseball?",
            options = listOf(
                "A game where every batter hits a home run",
                "A game where a pitcher allows no hits, walks, or baserunners across at least 9 innings",
                "A game that ends with a score of 10-0",
                "A game with zero fielding errors by either team"
            ),
            correctIndex = 1,
            explanation = "A Perfect Game requires 27 consecutive batters retired with 0 hits, 0 walks, and 0 baserunners allowed.",
            difficulty = Difficulty.NORMAL,
            category = "Records",
            funFact = "There have been only 24 official perfect games in over 150 years of Major League Baseball history."
        ),
        TriviaQuestion(
            id = "norm_012",
            question = "Which franchise has won the most World Series championships in MLB history?",
            options = listOf("St. Louis Cardinals", "New York Yankees", "Boston Red Sox", "Los Angeles Dodgers"),
            correctIndex = 1,
            explanation = "The New York Yankees have won 27 World Series titles, far more than any other franchise (Cardinals are second with 11).",
            difficulty = Difficulty.NORMAL,
            category = "World Series",
            funFact = "The Yankees won five consecutive World Series championships between 1949 and 1953."
        ),
        TriviaQuestion(
            id = "norm_013",
            question = "Who is the only player to have his number (42) retired across all Major League Baseball teams?",
            options = listOf("Babe Ruth", "Hank Aaron", "Jackie Robinson", "Roberto Clemente"),
            correctIndex = 2,
            explanation = "Commissioner Bud Selig universally retired Jackie Robinson's number 42 on April 15, 1997.",
            difficulty = Difficulty.NORMAL,
            category = "Honors",
            funFact = "Mariano Rivera was the last active player permitted to wear number 42 under the grandfather clause."
        ),
        TriviaQuestion(
            id = "norm_014",
            question = "In sabermetrics, what does the acronym 'WAR' stand for?",
            options = listOf(
                "Wins Above Replacement",
                "Weighted Average Runs",
                "Walks and Runs",
                "Win Average Ratio"
            ),
            correctIndex = 0,
            explanation = "WAR measures a player's total value in wins contributed to their team compared to a freely available replacement player.",
            difficulty = Difficulty.NORMAL,
            category = "Sabermetrics",
            funFact = "Babe Ruth leads all position players in career bWAR with 182.6."
        ),
        TriviaQuestion(
            id = "norm_015",
            question = "Which team's outfield wall features lush green ivy planted by Bill Veeck in 1937?",
            options = listOf("Dodger Stadium", "Wrigley Field", "Kauffman Stadium", "Oracle Park"),
            correctIndex = 1,
            explanation = "Wrigley Field, home of the Chicago Cubs, has its brick outfield walls draped in live Boston ivy.",
            difficulty = Difficulty.NORMAL,
            category = "Ballparks",
            funFact = "If a batted ball gets stuck in the Wrigley ivy, the outfielder raises both hands to request a ground-rule double."
        ),

        // ==================== EXPERT (HALL OF FAME) ====================
        TriviaQuestion(
            id = "exp_001",
            question = "Who pitched a 9-inning no-hitter while reportedly under the influence of LSD on June 12, 1970?",
            options = listOf("Dock Ellis", "Bill Lee", "Tug McGraw", "Bo Belinsky"),
            correctIndex = 0,
            explanation = "Pittsburgh Pirates pitcher Dock Ellis famously threw a no-hitter against the San Diego Padres at San Diego Stadium on LSD.",
            difficulty = Difficulty.EXPERT,
            category = "Wild Lore",
            funFact = "Ellis walked eight batters and hit one, but allowed zero base hits in the 2-0 Pirates victory."
        ),
        TriviaQuestion(
            id = "exp_002",
            question = "Who is the only pitcher in World Series history to throw a perfect game?",
            options = listOf("Sandy Koufax", "Don Larsen", "Bob Gibson", "Jack Morris"),
            correctIndex = 1,
            explanation = "Don Larsen of the New York Yankees tossed a perfect game in Game 5 of the 1956 World Series against the Brooklyn Dodgers.",
            difficulty = Difficulty.EXPERT,
            category = "World Series",
            funFact = "Yankees catcher Yogi Berra leapt into Larsen's arms after strike three to Dale Mitchell, creating one of sports' most iconic photos."
        ),
        TriviaQuestion(
            id = "exp_003",
            question = "Which Negro League legend and pitcher made his Major League debut as a 'rookie' at age 42 in 1948?",
            options = listOf("Josh Gibson", "Satchel Paige", "Cool Papa Bell", "Monte Irvin"),
            correctIndex = 1,
            explanation = "Satchel Paige joined the Cleveland Indians in 1948 at age 42, helping lead Cleveland to the 1948 World Series championship.",
            difficulty = Difficulty.EXPERT,
            category = "Negro Leagues",
            funFact = "Paige pitched his final Major League game in 1965 for the Kansas City Athletics at the age of 59, throwing 3 scoreless innings."
        ),
        TriviaQuestion(
            id = "exp_004",
            question = "What is the single-season Major League record for Runs Batted In (RBIs), set by Hack Wilson in 1930?",
            options = listOf("175", "184", "191", "202"),
            correctIndex = 2,
            explanation = "Hack Wilson drove in an astonishing 191 runs for the Chicago Cubs in 1930 (originally credited as 190 until an audit in 1999 added one).",
            difficulty = Difficulty.EXPERT,
            category = "Records",
            funFact = "Wilson also hit 56 home runs that season, an NL record that stood until the late 1990s."
        ),
        TriviaQuestion(
            id = "exp_005",
            question = "Who was the only player to hit two grand slams in a single inning in Major League history?",
            options = listOf("Fernando Tatís Sr.", "Alex Rodriguez", "Nomar Garciaparra", "Mark McGwire"),
            correctIndex = 0,
            explanation = "Fernando Tatís Sr. hit two grand slams in the third inning off Dodgers pitcher Chan Ho Park on April 23, 1999.",
            difficulty = Difficulty.EXPERT,
            category = "Rare Feats",
            funFact = "Hitting two grand slams in one inning off the SAME pitcher is considered one of baseball's most unbreakable occurrences."
        ),
        TriviaQuestion(
            id = "exp_006",
            question = "Under MLB rules, which of the following is required for the 'Infield Fly Rule' to be called?",
            options = listOf(
                "Two outs and bases loaded",
                "Fewer than two outs with runners on 1st and 2nd, or bases loaded",
                "Any time there is a pop-up in the infield",
                "Runner on third base with no outs"
            ),
            correctIndex = 1,
            explanation = "The Infield Fly Rule applies only with fewer than two outs and runners on 1st and 2nd, or bases loaded, preventing unfair double/triple plays.",
            difficulty = Difficulty.EXPERT,
            category = "Rules Nuance",
            funFact = "The rule was instituted in 1895 after clever infielders deliberately dropped pop flies to force out trapped runners."
        ),
        TriviaQuestion(
            id = "exp_007",
            question = "Who was the first player in Major League history to steal 130 bases in a single season (1982)?",
            options = listOf("Vince Coleman", "Lou Brock", "Rickey Henderson", "Tim Raines"),
            correctIndex = 2,
            explanation = "Rickey Henderson stole 130 bases in 1982 for the Oakland Athletics, breaking Lou Brock's single-season record of 118.",
            difficulty = Difficulty.EXPERT,
            category = "Records",
            funFact = "Rickey is baseball's all-time stolen base king with 1,406 career steals—nearly 500 more than Lou Brock in second place."
        ),
        TriviaQuestion(
            id = "exp_008",
            question = "Which pitcher threw consecutive no-hitters in back-to-back starts in June 1938, a feat never repeated in MLB history?",
            options = listOf("Johnny Vander Meer", "Bob Feller", "Dazzy Vance", "Carl Hubbell"),
            correctIndex = 0,
            explanation = "Johnny Vander Meer of the Cincinnati Reds no-hit the Boston Bees on June 11, then no-hit the Brooklyn Dodgers on June 15, 1938.",
            difficulty = Difficulty.EXPERT,
            category = "Rare Feats",
            funFact = "The second no-hitter was the first night game ever played at Brooklyn's Ebbets Field."
        ),
        TriviaQuestion(
            id = "exp_009",
            question = "What was the original nickname of the Houston Astros franchise when they were founded in 1962?",
            options = listOf("Houston Apollos", "Houston Colt .45s", "Houston Buffs", "Houston Rockets"),
            correctIndex = 1,
            explanation = "The team began play in 1962 as the Houston Colt .45s before renaming themselves the Astros in 1965 with the opening of the Astrodome.",
            difficulty = Difficulty.EXPERT,
            category = "Franchise History",
            funFact = "The Astrodome was dubbed the 'Eighth Wonder of the World' as the first multi-purpose, domed sports stadium."
        ),
        TriviaQuestion(
            id = "exp_010",
            question = "In 1968 ('The Year of the Pitcher'), Bob Gibson posted the modern lowest single-season ERA in MLB history. What was it?",
            options = listOf("1.12", "1.35", "0.98", "1.53"),
            correctIndex = 0,
            explanation = "Bob Gibson recorded a microscopic 1.12 ERA over 304.2 innings for the St. Louis Cardinals in 1968.",
            difficulty = Difficulty.EXPERT,
            category = "Pitching Mastery",
            funFact = "Gibson's dominant season prompted Major League Baseball to lower the pitcher's mound from 15 inches to 10 inches in 1969."
        ),
        TriviaQuestion(
            id = "exp_011",
            question = "Which catcher holds the Major League record for the most World Series rings won as a player with 10?",
            options = listOf("Johnny Bench", "Yogi Berra", "Roy Campanella", "Bill Dickey"),
            correctIndex = 1,
            explanation = "Yogi Berra won 10 World Series championships with the New York Yankees between 1947 and 1962.",
            difficulty = Difficulty.EXPERT,
            category = "World Series",
            funFact = "Berra played in 75 World Series games and appeared in 14 Fall Classics overall."
        ),
        TriviaQuestion(
            id = "exp_012",
            question = "In Sabermetrics, which pitching metric calculates what a pitcher's ERA would look like assuming league-average defense on balls in play?",
            options = listOf("WHIP", "FIP (Fielding Independent Pitching)", "BABIP", "SIERA"),
            correctIndex = 1,
            explanation = "FIP focuses solely on events a pitcher controls directly: strikeouts, unintentional walks, hit-by-pitches, and home runs.",
            difficulty = Difficulty.EXPERT,
            category = "Sabermetrics",
            funFact = "FIP is scaled to the league-average ERA so a 3.50 FIP represents the same overall quality as a 3.50 ERA."
        ),
        TriviaQuestion(
            id = "exp_013",
            question = "Who hit the famous walk-off home run in Game 7 of the 1960 World Series to defeat the New York Yankees?",
            options = listOf("Roberto Clemente", "Bill Mazeroski", "Dick Groat", "Hal Smith"),
            correctIndex = 1,
            explanation = "Bill Mazeroski of the Pittsburgh Pirates hit a bottom-of-the-9th walk-off blast over Forbes Field's brick wall off Ralph Terry.",
            difficulty = Difficulty.EXPERT,
            category = "World Series",
            funFact = "It remains the only walk-off home run to win Game 7 of a World Series in baseball history."
        ),
        TriviaQuestion(
            id = "exp_014",
            question = "Who was the only pitcher to win both the Cy Young Award and Rookie of the Year in the same season (1981)?",
            options = listOf("Dwight Gooden", "Fernando Valenzuela", "Mark Fidrych", "Hideo Nomo"),
            correctIndex = 1,
            explanation = "Fernando Valenzuela took baseball by storm in 1981, igniting 'Fernandomania' with the Dodgers and winning both awards.",
            difficulty = Difficulty.EXPERT,
            category = "Awards & History",
            funFact = "Valenzuela began the 1981 season 8-0 with a 0.50 ERA and seven complete games (including five shutouts)."
        ),
        TriviaQuestion(
            id = "exp_015",
            question = "Which legendary player was known as the 'Say Hey Kid' and made 'The Catch' in the 1954 World Series?",
            options = listOf("Hank Aaron", "Willie Mays", "Ernie Banks", "Duke Snider"),
            correctIndex = 1,
            explanation = "Willie Mays made the iconic over-the-shoulder catch 425 feet from home plate in Game 1 of the 1954 World Series at the Polo Grounds.",
            difficulty = Difficulty.EXPERT,
            category = "Legends",
            funFact = "Mays hit 660 home runs and won 12 consecutive Gold Glove Awards in center field."
        )
    )
}
