# Module 4 Notes: Git and GitHub Workflow

## What I Learned
- **Local vs. remote:** `git init` creates a local repository; `git remote add origin <url>`
  links it to GitHub so work can be pushed and shared.
- **The commit cycle:** edit ? `git add` (stage) ? `git commit` (snapshot) ? `git push` (upload).
  Files have to be saved *and* staged before a commit picks them up.
- **Small, focused commits:** one commit per module with a clear message makes the
  history easy to read and review.
- **`.gitignore`:** keeps generated files like `*.class` out of the repo so only source code is tracked.
- **Identity:** Git needs `user.name` and `user.email` configured before the first commit.
- **Branches:** a feature branch (like this one) lets me work on changes without touching
  `main`, then merge them in through a pull request.

## Commands I Used Most
    git status
    git add <path>
    git commit -m "message"
    git push
    git log --oneline
    git checkout -b <branch>
