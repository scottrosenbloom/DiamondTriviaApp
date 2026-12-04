package com.example.data

data class MlbTeam(
    val name: String,
    val city: String,
    val abbreviation: String,
    val league: String
)

object MlbTeams {
    val allTeams: List<MlbTeam> = listOf(
        MlbTeam("Arizona Diamondbacks", "Phoenix", "ARI", "NL West"),
        MlbTeam("Atlanta Braves", "Atlanta", "ATL", "NL East"),
        MlbTeam("Baltimore Orioles", "Baltimore", "BAL", "AL East"),
        MlbTeam("Boston Red Sox", "Boston", "BOS", "AL East"),
        MlbTeam("Chicago Cubs", "Chicago", "CHC", "NL Central"),
        MlbTeam("Chicago White Sox", "Chicago", "CWS", "AL Central"),
        MlbTeam("Cincinnati Reds", "Cincinnati", "CIN", "NL Central"),
        MlbTeam("Cleveland Guardians", "Cleveland", "CLE", "AL Central"),
        MlbTeam("Colorado Rockies", "Denver", "COL", "NL West"),
        MlbTeam("Detroit Tigers", "Detroit", "DET", "AL Central"),
        MlbTeam("Houston Astros", "Houston", "HOU", "AL West"),
        MlbTeam("Kansas City Royals", "Kansas City", "KC", "AL Central"),
        MlbTeam("Los Angeles Angels", "Anaheim", "LAA", "AL West"),
        MlbTeam("Los Angeles Dodgers", "Los Angeles", "LAD", "NL West"),
        MlbTeam("Miami Marlins", "Miami", "MIA", "NL East"),
        MlbTeam("Milwaukee Brewers", "Milwaukee", "MIL", "NL Central"),
        MlbTeam("Minnesota Twins", "Minneapolis", "MIN", "AL Central"),
        MlbTeam("New York Mets", "New York", "NYM", "NL East"),
        MlbTeam("New York Yankees", "New York", "NYY", "AL East"),
        MlbTeam("Oakland Athletics", "Oakland", "OAK", "AL West"),
        MlbTeam("Philadelphia Phillies", "Philadelphia", "PHI", "NL East"),
        MlbTeam("Pittsburgh Pirates", "Pittsburgh", "PIT", "NL Central"),
        MlbTeam("San Diego Padres", "San Diego", "SD", "NL West"),
        MlbTeam("San Francisco Giants", "San Francisco", "SF", "NL West"),
        MlbTeam("Seattle Mariners", "Seattle", "SEA", "AL West"),
        MlbTeam("St. Louis Cardinals", "St. Louis", "STL", "NL Central"),
        MlbTeam("Tampa Bay Rays", "St. Petersburg", "TB", "AL East"),
        MlbTeam("Texas Rangers", "Arlington", "TEX", "AL West"),
        MlbTeam("Toronto Blue Jays", "Toronto", "TOR", "AL East"),
        MlbTeam("Washington Nationals", "Washington", "WSH", "NL East")
    )
}
