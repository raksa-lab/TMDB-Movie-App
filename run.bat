@echo off
echo Compiling Movie Search System...
javac -encoding UTF-8 -d out -cp "lib/gson-2.10.1.jar" src/moviesearch/utils/Constants.java src/moviesearch/models/Media.java src/moviesearch/models/Movie.java src/moviesearch/models/TVShow.java src/moviesearch/dto/SearchResult.java src/moviesearch/dto/VideoResponse.java src/moviesearch/dto/VideosList.java src/moviesearch/api/ApiClient.java src/moviesearch/api/MovieService.java src/moviesearch/ui/ConsoleUI.java src/moviesearch/Main.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Starting Movie Search System...
java -cp "out;lib/gson-2.10.1.jar" moviesearch.Main