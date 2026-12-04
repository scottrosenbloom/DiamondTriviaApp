package com.example.data

import com.example.model.Difficulty
import com.example.model.TriviaQuestion
import kotlin.random.Random

class ProceduralQuestionEngine {

    // Tracks served question IDs in the current active game session
    private val servedQuestionIds = mutableSetOf<String>()

    fun resetSession() {
        servedQuestionIds.clear()
    }

    fun getNextQuestion(difficulty: Difficulty): TriviaQuestion {
        // First try to find an unseen curated question matching difficulty
        val availableCurated = BaseballQuestionBank.curatedQuestions
            .filter { it.difficulty == difficulty && !servedQuestionIds.contains(it.id) }
            .shuffled()

        if (availableCurated.isNotEmpty()) {
            val q = availableCurated.first()
            servedQuestionIds.add(q.id)
            return q
        }

        // If curated questions for this difficulty are exhausted, synthesize procedurally
        var attempts = 0
        while (attempts < 50) {
            val synthesized = generateProceduralQuestion(difficulty)
            if (!servedQuestionIds.contains(synthesized.id)) {
                servedQuestionIds.add(synthesized.id)
                return synthesized
            }
            attempts++
        }

        // Ultimate fallback with unique ID suffix to strictly preserve no-repeat guarantee
        val uniqueFallbackId = "fallback_${difficulty.id}_${System.currentTimeMillis()}_${Random.nextInt(1000)}"
        servedQuestionIds.add(uniqueFallbackId)
        val template = BaseballQuestionBank.curatedQuestions.filter { it.difficulty == difficulty }.random()
        return template.copy(id = uniqueFallbackId)
    }

    private fun generateProceduralQuestion(difficulty: Difficulty): TriviaQuestion {
        return when (difficulty) {
            Difficulty.EASY -> generateEasyProcedural()
            Difficulty.NORMAL -> generateNormalProcedural()
            Difficulty.EXPERT -> generateExpertProcedural()
        }
    }

    // ==================== PROCEDURAL GENERATORS ====================

    private fun generateEasyProcedural(): TriviaQuestion {
        val generators = listOf(
            ::generateTeamCityQuestion,
            ::generateBallparkNameQuestion,
            ::generateFamousJerseyNumberEasy
        )
        return generators.random().invoke()
    }

    private fun generateNormalProcedural(): TriviaQuestion {
        val generators = listOf(
            ::generateWorldSeriesChampionQuestion,
            ::generate3000HitClubQuestion,
            ::generate500HomeRunQuestion,
            ::generateCyYoungWinnerQuestion
        )
        return generators.random().invoke()
    }

    private fun generateExpertProcedural(): TriviaQuestion {
        val generators = listOf(
            ::generateMvpWinnerQuestion,
            ::generateHistoricStatsQuestion,
            ::generateBallparkDimensionQuestion,
            ::generateObscureRecordQuestion
        )
        return generators.random().invoke()
    }

    // --- EASY GENERATOR HELPERS ---

    private fun generateTeamCityQuestion(): TriviaQuestion {
        val teams = listOf(
            Triple("Dodgers", "Los Angeles", listOf("San Francisco", "San Diego", "Phoenix")),
            Triple("Red Sox", "Boston", listOf("Philadelphia", "New York", "Baltimore")),
            Triple("Cubs", "Chicago", listOf("Detroit", "Milwaukee", "St. Louis")),
            Triple("Braves", "Atlanta", listOf("Miami", "Charlotte", "Nashville")),
            Triple("Cardinals", "St. Louis", listOf("Kansas City", "Cincinnati", "Pittsburgh")),
            Triple("Phillies", "Philadelphia", listOf("Pittsburgh", "Baltimore", "New York")),
            Triple("Mariners", "Seattle", listOf("Portland", "San Francisco", "Vancouver")),
            Triple("Astros", "Houston", listOf("Dallas", "San Antonio", "Austin")),
            Triple("Blue Jays", "Toronto", listOf("Montreal", "Vancouver", "Ottawa")),
            Triple("Rockies", "Denver", listOf("Salt Lake City", "Phoenix", "Las Vegas"))
        )
        val item = teams.random()
        val id = "proc_team_city_${item.first.lowercase()}"
        val options = (item.third + item.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Which city is the home of the Major League '${item.first}'?",
            options = options,
            correctIndex = options.indexOf(item.second),
            explanation = "The ${item.first} play their home games representing ${item.second}.",
            difficulty = Difficulty.EASY,
            category = "MLB Franchises",
            funFact = "MLB features 30 franchises across North America."
        )
    }

    private fun generateBallparkNameQuestion(): TriviaQuestion {
        val parks = listOf(
            Triple("Dodger Stadium", "Los Angeles Dodgers", listOf("San Francisco Giants", "San Diego Padres", "Arizona Diamondbacks")),
            Triple("Yankee Stadium", "New York Yankees", listOf("New York Mets", "Boston Red Sox", "Philadelphia Phillies")),
            Triple("Wrigley Field", "Chicago Cubs", listOf("Chicago White Sox", "Cincinnati Reds", "Milwaukee Brewers")),
            Triple("Fenway Park", "Boston Red Sox", listOf("New York Yankees", "Baltimore Orioles", "Toronto Blue Jays")),
            Triple("Oracle Park", "San Francisco Giants", listOf("Oakland Athletics", "Seattle Mariners", "Los Angeles Angels")),
            Triple("Busch Stadium", "St. Louis Cardinals", listOf("Kansas City Royals", "Pittsburgh Pirates", "Cleveland Guardians")),
            Triple("Coors Field", "Colorado Rockies", listOf("Arizona Diamondbacks", "Minnesota Twins", "Texas Rangers")),
            Triple("Petco Park", "San Diego Padres", listOf("Los Angeles Dodgers", "San Francisco Giants", "Houston Astros")),
            Triple("PNC Park", "Pittsburgh Pirates", listOf("Philadelphia Phillies", "Cleveland Guardians", "Detroit Tigers"))
        )
        val park = parks.random()
        val id = "proc_ballpark_${park.first.replace(" ", "_").lowercase()}"
        val options = (park.third + park.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Which Major League team calls '${park.first}' their home ballpark?",
            options = options,
            correctIndex = options.indexOf(park.second),
            explanation = "${park.first} is the iconic home stadium of the ${park.second}.",
            difficulty = Difficulty.EASY,
            category = "Ballparks",
            funFact = "Each MLB ballpark has unique outfield dimensions and architectural features."
        )
    }

    private fun generateFamousJerseyNumberEasy(): TriviaQuestion {
        val jerseys = listOf(
            Triple("Derek Jeter", "#2", listOf("#10", "#7", "#13")),
            Triple("Babe Ruth", "#3", listOf("#7", "#9", "#44")),
            Triple("Lou Gehrig", "#4", listOf("#5", "#8", "#12")),
            Triple("Jackie Robinson", "#42", listOf("#24", "#32", "#50")),
            Triple("Ted Williams", "#9", listOf("#15", "#34", "#19")),
            Triple("Mickey Mantle", "#7", listOf("#17", "#27", "#3"))
        )
        val j = jerseys.random()
        val id = "proc_jersey_${j.first.replace(" ", "_").lowercase()}"
        val options = (j.third + j.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "What iconic uniform number was worn and retired for ${j.first}?",
            options = options,
            correctIndex = options.indexOf(j.second),
            explanation = "${j.first} famously wore ${j.second} throughout their legendary baseball career.",
            difficulty = Difficulty.EASY,
            category = "Retired Numbers",
            funFact = "Uniform numbers were originally assigned according to players' spots in the batting order."
        )
    }

    // --- NORMAL GENERATOR HELPERS ---

    private fun generateWorldSeriesChampionQuestion(): TriviaQuestion {
        val series = listOf(
            Triple(2024, "Los Angeles Dodgers", listOf("New York Yankees", "Philadelphia Phillies", "Cleveland Guardians")),
            Triple(2023, "Texas Rangers", listOf("Arizona Diamondbacks", "Houston Astros", "Philadelphia Phillies")),
            Triple(2022, "Houston Astros", listOf("Philadelphia Phillies", "San Diego Padres", "New York Yankees")),
            Triple(2021, "Atlanta Braves", listOf("Houston Astros", "Los Angeles Dodgers", "Boston Red Sox")),
            Triple(2020, "Los Angeles Dodgers", listOf("Tampa Bay Rays", "Atlanta Braves", "Houston Astros")),
            Triple(2019, "Washington Nationals", listOf("Houston Astros", "Los Angeles Dodgers", "St. Louis Cardinals")),
            Triple(2018, "Boston Red Sox", listOf("Los Angeles Dodgers", "Houston Astros", "Milwaukee Brewers")),
            Triple(2017, "Houston Astros", listOf("Los Angeles Dodgers", "New York Yankees", "Chicago Cubs")),
            Triple(2016, "Chicago Cubs", listOf("Cleveland Indians", "Toronto Blue Jays", "Los Angeles Dodgers")),
            Triple(2015, "Kansas City Royals", listOf("New York Mets", "Toronto Blue Jays", "Chicago Cubs")),
            Triple(2014, "San Francisco Giants", listOf("Kansas City Royals", "St. Louis Cardinals", "Baltimore Orioles")),
            Triple(2013, "Boston Red Sox", listOf("St. Louis Cardinals", "Detroit Tigers", "Los Angeles Dodgers")),
            Triple(2012, "San Francisco Giants", listOf("Detroit Tigers", "New York Yankees", "St. Louis Cardinals")),
            Triple(2011, "St. Louis Cardinals", listOf("Texas Rangers", "Milwaukee Brewers", "Detroit Tigers")),
            Triple(2010, "San Francisco Giants", listOf("Texas Rangers", "Philadelphia Phillies", "New York Yankees")),
            Triple(2009, "New York Yankees", listOf("Philadelphia Phillies", "Los Angeles Angels", "Los Angeles Dodgers")),
            Triple(2008, "Philadelphia Phillies", listOf("Tampa Bay Rays", "Boston Red Sox", "Los Angeles Dodgers")),
            Triple(2005, "Chicago White Sox", listOf("Houston Astros", "Los Angeles Angels", "St. Louis Cardinals")),
            Triple(2004, "Boston Red Sox", listOf("St. Louis Cardinals", "New York Yankees", "Houston Astros")),
            Triple(2001, "Arizona Diamondbacks", listOf("New York Yankees", "Seattle Mariners", "Atlanta Braves"))
        )
        val s = series.random()
        val id = "proc_ws_${s.first}"
        val options = (s.third + s.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Which franchise won the ${s.first} World Series championship?",
            options = options,
            correctIndex = options.indexOf(s.second),
            explanation = "The ${s.second} captured the World Series title in ${s.first}.",
            difficulty = Difficulty.NORMAL,
            category = "World Series",
            funFact = "The World Series trophy is formally titled 'The Commissioner's Trophy'."
        )
    }

    private fun generate3000HitClubQuestion(): TriviaQuestion {
        val hitters = listOf(
            Triple("Albert Pujols", "3,384", listOf("2,850", "2,980", "3,110")),
            Triple("Derek Jeter", "3,465", listOf("3,115", "3,250", "3,610")),
            Triple("Adrian Beltre", "3,166", listOf("2,940", "3,010", "3,320")),
            Triple("Miguel Cabrera", "3,174", listOf("2,890", "3,050", "3,280")),
            Triple("Ichiro Suzuki", "3,089 (MLB only)", listOf("2,800", "2,950", "3,300")),
            Triple("Alex Rodriguez", "3,115", listOf("2,980", "3,250", "3,400"))
        )
        val h = hitters.random()
        val id = "proc_3000_${h.first.replace(" ", "_").lowercase()}"
        val options = (h.third + h.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Approximately how many career hits did 3,000-Hit Club legend ${h.first} amass in MLB?",
            options = options,
            correctIndex = options.indexOf(h.second),
            explanation = "${h.first} finished their Major League career with ${h.second} base hits.",
            difficulty = Difficulty.NORMAL,
            category = "Milestones",
            funFact = "Only 33 players in Major League Baseball history have reached the 3,000-hit milestone."
        )
    }

    private fun generate500HomeRunQuestion(): TriviaQuestion {
        val sluggers = listOf(
            Triple("Ken Griffey Jr.", "630", listOf("586", "602", "660")),
            Triple("Jim Thome", "612", listOf("575", "586", "630")),
            Triple("Sammy Sosa", "609", listOf("560", "580", "630")),
            Triple("Albert Pujols", "703", listOf("680", "696", "720")),
            Triple("David Ortiz", "541", listOf("510", "525", "565")),
            Triple("Manny Ramirez", "555", listOf("520", "540", "575"))
        )
        val s = sluggers.random()
        val id = "proc_500hr_${s.first.replace(" ", "_").lowercase()}"
        val options = (s.third + s.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "How many career home runs did 500-HR club slugger ${s.first} hit in MLB?",
            options = options,
            correctIndex = options.indexOf(s.second),
            explanation = "${s.first} retired with an impressive ${s.second} career home runs.",
            difficulty = Difficulty.NORMAL,
            category = "Power Hitters",
            funFact = "Only 28 players in Major League history have hit 500 or more career home runs."
        )
    }

    private fun generateCyYoungWinnerQuestion(): TriviaQuestion {
        val winners = listOf(
            Triple(2023, "Gerrit Cole (AL) / Blake Snell (NL)", listOf("Zack Wheeler / Spencer Strider", "Kevin Gausman / Logan Webb", "Sonny Gray / Justin Steele")),
            Triple(2022, "Justin Verlander (AL) / Sandy Alcantara (NL)", listOf("Dylan Cease / Max Fried", "Alek Manoah / Julio Urias", "Shohei Ohtani / Zac Gallen")),
            Triple(2021, "Robbie Ray (AL) / Corbin Burnes (NL)", listOf("Gerrit Cole / Zack Wheeler", "Lance Lynn / Max Scherzer", "Nathan Eovaldi / Walker Buehler")),
            Triple(2020, "Shane Bieber (AL) / Trevor Bauer (NL)", listOf("Kenta Maeda / Yu Darvish", "Hyun Jin Ryu / Jacob deGrom", "Dallas Keuchel / Dinelson Lamet")),
            Triple(2019, "Justin Verlander (AL) / Jacob deGrom (NL)", listOf("Gerrit Cole / Hyun Jin Ryu", "Charlie Morton / Max Scherzer", "Shane Bieber / Jack Flaherty"))
        )
        val w = winners.random()
        val id = "proc_cy_winner_${w.first}"
        val options = (w.third + w.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Who won the Cy Young Awards in the ${w.first} MLB season?",
            options = options,
            correctIndex = options.indexOf(w.second),
            explanation = "In ${w.first}, the Cy Young honors went to ${w.second}.",
            difficulty = Difficulty.NORMAL,
            category = "Cy Young Awards",
            funFact = "The Cy Young Award is named after Hall of Fame pitcher Cy Young, who won an all-time record 511 games."
        )
    }

    // --- EXPERT GENERATOR HELPERS ---

    private fun generateMvpWinnerQuestion(): TriviaQuestion {
        val mvps = listOf(
            Triple(2024, "Aaron Judge (AL) / Shohei Ohtani (NL)", listOf("Bobby Witt Jr. / Francisco Lindor", "Juan Soto / Ketel Marte", "Gunnar Henderson / Bryce Harper")),
            Triple(2023, "Shohei Ohtani (AL) / Ronald Acuna Jr. (NL)", listOf("Corey Seager / Mookie Betts", "Marcus Semien / Freddie Freeman", "Kyle Tucker / Matt Olson")),
            Triple(2022, "Aaron Judge (AL) / Paul Goldschmidt (NL)", listOf("Shohei Ohtani / Manny Machado", "Yordan Alvarez / Nolan Arenado", "Jose Ramirez / Freddie Freeman")),
            Triple(2021, "Shohei Ohtani (AL) / Bryce Harper (NL)", listOf("Vladimir Guerrero Jr. / Juan Soto", "Marcus Semien / Fernando Tatis Jr.", "Salvador Perez / Brandon Crawford")),
            Triple(2018, "Mookie Betts (AL) / Christian Yelich (NL)", listOf("Mike Trout / Javier Baez", "Jose Ramirez / Nolan Arenado", "Alex Bregman / Freddie Freeman")),
            Triple(2012, "Miguel Cabrera (AL) / Buster Posey (NL)", listOf("Mike Trout / Ryan Braun", "Adrian Beltre / Yadier Molina", "Robinson Cano / Chase Headley"))
        )
        val m = mvps.random()
        val id = "proc_mvp_${m.first}"
        val options = (m.third + m.second).shuffled()
        return TriviaQuestion(
            id = id,
            question = "Who were the MVP Award recipients in the ${m.first} Major League Baseball season?",
            options = options,
            correctIndex = options.indexOf(m.second),
            explanation = "The ${m.first} MVP awards were claimed by ${m.second}.",
            difficulty = Difficulty.EXPERT,
            category = "MVP Lore",
            funFact = "Barry Bonds holds the all-time record for the most MVP awards won with seven."
        )
    }

    private data class StatItem(val player: String, val value: String, val metric: String, val decoys: List<String>)
    private data class DimItem(val park: String, val distance: String, val location: String, val decoys: List<String>)
    private data class ObscureItem(val player: String, val value: String, val feat: String, val decoys: List<String>)

    private fun generateHistoricStatsQuestion(): TriviaQuestion {
        val stats = listOf(
            StatItem("Cy Young", "511", "career pitching wins", listOf("417", "373", "450")),
            StatItem("Walter Johnson", "417", "career pitching wins", listOf("373", "511", "363")),
            StatItem("Rickey Henderson", "1,406", "career stolen bases", listOf("938", "1,180", "1,250")),
            StatItem("Nolan Ryan", "7", "career no-hitters pitched", listOf("4", "5", "9")),
            StatItem("Sandy Koufax", "4", "career no-hitters pitched (including 1 perfect game)", listOf("2", "3", "6")),
            StatItem("Ichiro Suzuki", "262", "single-season hits (2004 record)", listOf("240", "254", "271")),
            StatItem("Aaron Judge", "62", "AL single-season home runs (2022 record)", listOf("60", "61", "65")),
            StatItem("Pedro Martinez", "1.74", "ERA in the steroid-era 2000 season (AL average was 4.91)", listOf("2.10", "1.95", "1.52"))
        )
        val s = stats.random()
        val id = "proc_stat_${s.player.replace(" ", "_").lowercase()}"
        val options = (s.decoys + s.value).shuffled()
        return TriviaQuestion(
            id = id,
            question = "What is the exact historic record number of ${s.metric} credited to ${s.player}?",
            options = options,
            correctIndex = options.indexOf(s.value),
            explanation = "${s.player} achieved the legendary total of ${s.value} ${s.metric}.",
            difficulty = Difficulty.EXPERT,
            category = "Historic Stats",
            funFact = "Many baseball historians consider this among the most unassailable records in sports."
        )
    }

    private fun generateBallparkDimensionQuestion(): TriviaQuestion {
        val dims = listOf(
            DimItem("Fenway Park's Green Monster", "310 feet", "down the left field foul line", listOf("302 feet", "320 feet", "328 feet")),
            DimItem("Minute Maid Park's Crawford Boxes", "315 feet", "to left field", listOf("305 feet", "325 feet", "335 feet")),
            DimItem("Oracle Park's McCovey Cove right field wall", "309 feet", "down the right field line", listOf("320 feet", "300 feet", "314 feet")),
            DimItem("Yankee Stadium's short porch in right field", "314 feet", "down the right field line", listOf("302 feet", "318 feet", "325 feet")),
            DimItem("Comerica Park's center field wall", "420 feet", "to straightaway center field", listOf("405 feet", "410 feet", "430 feet"))
        )
        val d = dims.random()
        val id = "proc_dim_${d.park.replace(" ", "_").lowercase()}"
        val options = (d.decoys + d.distance).shuffled()
        return TriviaQuestion(
            id = id,
            question = "What is the official marked distance of ${d.park} ${d.location}?",
            options = options,
            correctIndex = options.indexOf(d.distance),
            explanation = "The distance is precisely ${d.distance} ${d.location}.",
            difficulty = Difficulty.EXPERT,
            category = "Ballpark Dimensions",
            funFact = "Unlike other sports with uniform rink or court sizes, every MLB outfield has custom geometry."
        )
    }

    private fun generateObscureRecordQuestion(): TriviaQuestion {
        val records = listOf(
            ObscureItem("Eddie Gaedel", "1/8", "uniform number worn by the shortest player in MLB history (3 ft 7 in, 1951)", listOf("#0", "#99", "#1")),
            ObscureItem("Johnny Vander Meer", "2", "consecutive no-hitters thrown in back-to-back starts in 1938", listOf("3", "4", "1")),
            ObscureItem("Harvey Haddix", "12", "perfect innings pitched in a single 1959 game before losing in the 13th", listOf("9", "10", "11")),
            ObscureItem("Mark Buehrle", "45", "consecutive batters retired in 2009 across three starts (MLB record)", listOf("38", "41", "50")),
            ObscureItem("Tony Gwynn", "434", "total career strikeouts over 20 seasons and 10,232 plate appearances", listOf("720", "950", "1,200"))
        )
        val r = records.random()
        val id = "proc_obscure_${r.player.replace(" ", "_").lowercase()}"
        val options = (r.decoys + r.value).shuffled()
        return TriviaQuestion(
            id = id,
            question = "What was the astonishing number associated with ${r.player}'s ${r.feat}?",
            options = options,
            correctIndex = options.indexOf(r.value),
            explanation = "${r.player} is recorded in MLB lore with ${r.value} for ${r.feat}.",
            difficulty = Difficulty.EXPERT,
            category = "Deep Lore",
            funFact = "Tony Gwynn faced Greg Maddux, Tom Glavine, John Smoltz, and Pedro Martinez a combined 287 times and was never struck out once by Maddux or Glavine."
        )
    }
}
