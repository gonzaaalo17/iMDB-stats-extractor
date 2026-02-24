# group07

Educational project part of the Software Engineering course.

## iMDB stats extractor
The program:
1. reads some movie metadata (source: IMDb) from a CSV le, on disk
2. calculates some statistical values:
      - total number of movies
      - average movies run-time
      - best director
      - most present actor/actress
      - most productive year

3. writes the resulting statistical data to a CSV le, on disk
4. takes the input le path and the output le path from a user’s preferences le
5. runs as a stand-alone executable, from the command line (i.e., there is no GUI)
6. runs transparently on both MS-Windows, MacOS, and GNU/Linux