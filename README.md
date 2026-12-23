# क्विज चौतारी · Quiz Chautari

<img src="icons/icon-512.png" width="120" alt="Quiz Chautari app icon">

A general knowledge quiz book that works as an app, in Nepali and English.

- 13,140 multiple-choice questions in 12 chapters: Nepal, heritage, history, government, the world, science, maths, IT, sports, language, people and books, maps and flags
- A five-minute daily journey, levels that grow a tree, badges and a weekly quiz
- 30 games, from Ludo, Bagh-Chal and Sudoku to penalty kicks, quiz cricket and madal beats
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
