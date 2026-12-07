package Git_Interview_quesions;

public class Git_Commands {

    /*
    What is the difference between "pull" and "fetch" for git commands
    In Git, fetch and pull both download changes from a remote repository, but they differ in what happens
    after the download.

    1. git fetch
    fetch downloads the latest commits, branches, and tags from the remote repository without modifying
    your current branch.

     git fetch
     Downloads the latest changes from the remote repository without changing your current branch.
     Ex:- git fetch origin

     What happens?
    Downloads new commits from the remote.
    Updates remote-tracking branches (e.g., origin/main).
    Does not merge changes into your local branch.
    Safe to use when you just want to see what changed.

    Example:
    git fetch origin
    git log HEAD..origin/main --oneline

    Simple Example
    Suppose:
    Remote main: A --- B --- C
    Your local main:  A --- B
    After git fetch
    Local main: A --- B
    origin/main: A --- B --- C
    Your branch is unchanged.

    After git pull: A --- B --- C
     Your local branch is updated automatically.

     When to Use Which?
     Command	Downloads Changes	Updates Local Branch	Safe for Review
    git fetch	    ✅	                    ❌	                    ✅
    git pull	    ✅	                    ✅	                    ❌

    Interview Answer (Short)
    git fetch downloads the latest changes from the remote repository and updates remote-tracking
    branches without changing my local branch.
    git pull performs a fetch and then merges (or rebases) those changes into my current local branch,
    updating my working copy automatically.

    For automation framework development, many teams prefer git fetch first, review the changes, and
    then merge/rebase, especially when multiple testers and developers are working on the same codebase.

    lk*/
}
