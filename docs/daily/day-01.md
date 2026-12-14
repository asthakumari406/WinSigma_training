## Git Commands Practised
- `git init` – To create a Git repository.
- `git clone` – To copy a repository.
- `git status` – To check changes.
- `git add` – To add files for commit.
- `git commit -m "message"` – To save changes.
- `git push` – To upload changes to GitHub.
- `git pull` – To get the latest changes.
- `git branch` – To check branches.
- `git checkout` – To switch branches.
- `git checkout -b` – To create a new branch.
- `git merge` – To merge branches.
- `git diff` – To see file changes.
- `git diff --check` – To check formatting issues.
- `git log --oneline` – To see commit history.
- `git log --oneline --graph --all` – To see branch and merge history.
- `git restore` – To discard file changes.
- `git restore --staged` – To unstage files.

## Commands Used for Merge Conflict Practice
```
git checkout day-01
git checkout main
git pull origin main
git merge main
git status
git add docs/daily/conflict-demo.md
git commit -m "fix: resolve conflict in conflict-demo.md"
git push origin day-01
```

## Commands Used for Checking Changes

```
git status
git diff
git diff --check
git log --oneline --graph --all
```
