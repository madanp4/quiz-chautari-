# क्विजमाण्डू · Quizmandu

<img src="icons/icon-512.png" width="120" alt="Quizmandu app icon">

A general knowledge quiz book that works as an app, in Nepali and English.

- 13,190 multiple-choice questions in 12 chapters: Nepal, heritage, history, government, the world, science, maths, IT, sports, language, people and books, maps and flags
- 2,208 short lessons that teach a few facts, then practise them in six ways; each lesson opens one of Nepal's 77 districts on your map
- A wrong answer shows what your choice really belongs to
- A five-minute daily journey, levels that grow a town, badges and a weekly quiz
- 38 games, from chess, carrom, Ludo and Bagh-Chal to basketball, penalty kicks, Dandi Biyo and kite fighting
- Challenge a friend: the same ten questions travel inside a link, with no account needed
- An offline teacher that explains answers and searches the whole book, with no internet and no AI
- Festival quizzes with medals, a daily reminder, and questions read aloud
- Tests, 50-question papers, review of missed questions, and your own chapters
- Works offline once opened

## Folders

| Folder | What it holds |
| --- | --- |
| `docs/` | The app itself, ready for GitHub Pages |
| `android/` | Android app source and build script |
| `icons/` | App icon |

## Run it

Serve `docs/` over a local web server, for example `python3 -m http.server -d docs`, and open the address it prints.

To put it online, open **Settings > Pages**, choose **Deploy from a branch**, then `main` and `/docs`.

## Android build

`android/build.sh` needs the Android build tools, your own signing key at `android/quiz.keystore`, and its password in `QUIZ_KEY_PASS`. The key is never committed.

## A note on the questions

The maths answers have been worked out twice by separate programs, and the element, capital, currency and phone code answers were compared with a second source. The rest has not been checked by a subject expert. If you find a mistake, please open an issue.
