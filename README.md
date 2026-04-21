# Movie Search System

A console-based Movie Search System in Java using Object-Oriented Programming principles and TMDB API integration.

## Features

- **Search Movies**: Search for movies using the TMDB API
- **Paginated Results**: Navigate through multiple pages of results
- **Movie Details**: View detailed information about any movie
- **Trailer Links**: Get YouTube trailer links for movies
- **Modern UI**: Styled ASCII art interface with colors
- **OOP Design**: Clean separation with Media/Movie/TVShow hierarchy

## Project Structure

```
Mini Project Java/
├── src/
│   └── moviesearch/
│       ├── Main.java                    # Entry point
│       ├── models/
│       │   ├── Media.java               # Parent class
│       │   ├── Movie.java               # Child class
│       │   └── TVShow.java              # Optional child
│       ├── api/
│       │   ├── ApiClient.java           # HTTP client
│       │   └── MovieService.java        # API business logic
│       ├── ui/
│       │   └── ConsoleUI.java           # Console display
│       ├── dto/
│       │   ├── SearchResult.java        # Search response
│       │   └── VideoResponse.java       # Trailer data
│       └── utils/
│           └── Constants.java           # API config
├── lib/
│   └── gson-2.10.1.jar                  # JSON parsing
└── out/                                 # Compiled classes
```

## Requirements

- Java 11 or higher (for modern HttpClient)
- Gson library (included in lib/)

## How to Compile

```bash
javac -encoding UTF-8 -d out -cp "lib/gson-2.10.1.jar" src/moviesearch/utils/Constants.java src/moviesearch/models/Media.java src/moviesearch/models/Movie.java src/moviesearch/models/TVShow.java src/moviesearch/dto/SearchResult.java src/moviesearch/dto/VideoResponse.java src/moviesearch/dto/VideosList.java src/moviesearch/api/ApiClient.java src/moviesearch/api/MovieService.java src/moviesearch/ui/ConsoleUI.java src/moviesearch/Main.java
```

## How to Run

```bash
java -cp "out;lib/gson-2.10.1.jar" moviesearch.Main
```

On Linux/Mac:
```bash
java -cp "out:lib/gson-2.10.1.jar" moviesearch.Main
```

## Usage

1. **Start the application** - You'll see a styled ASCII banner
2. **Enter a movie title** - Type any movie name and press Enter
3. **Navigate results**:
   - `[n]` - Next page
   - `[p]` - Previous page
   - `[g]` - Go to specific page
   - `[md]` - View movie details (enter movie ID)
   - `[s]` - Start new search
   - `[e]` - Exit the application

## API Used

This application uses [The Movie Database (TMDB)](https://www.themoviedb.org/) API to fetch real-time movie data.

## OOP Design

### Class Hierarchy

```
Media (abstract parent)
├── id
├── title
├── releaseDate
├── rating
│
├── Movie (extends Media)
│   ├── overview
│   ├── language
│   ├── trailerUrl
│   └── posterPath
│
└── TVShow (extends Media)
    ├── numberOfSeasons
    ├── numberOfEpisodes
    └── status
```

### Separation of Concerns

- **Models**: Data structures (Media, Movie, TVShow)
- **API Layer**: HTTP communication and JSON parsing
- **UI Layer**: Console display and user input
- **DTOs**: Data transfer objects for API responses

## License

This project is for educational purposes as part of a Mini Project for Year 3 ISTAD course.