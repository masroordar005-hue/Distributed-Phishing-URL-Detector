# Distributed Phishing URL Detector — G#13
Java 17 Swing application with TCP worker processes, parallel URL feature extraction, CPU-only scoring. No URLs are visited. Results are heuristic, not proof of safety. Sample URLs are synthetic/reserved examples.

## Team ownership
- Abdullah: TCP master, worker, batch distribution, result collection.
- Hamza: URL features, scoring and local parallel analysis.
- Masroor: Swing GUI, dataset, performance comparison and integration tests (tests folder).

## Windows quick start (PowerShell, VS Code)
Install JDK 17 or later and Git; verify `java -version`, `javac -version`, `git --version`. Open the extracted root folder in VS Code. Run:
```powershell
Set-ExecutionPolicy -Scope Process Bypass
.\build.ps1
```
Open three terminals in the same root and run one command in each:
```powershell
java -cp out pdc.Worker 5001
java -cp out pdc.Worker 5002
java -cp out pdc.App
```
Click Distributed scan. Load `Masroor/data/sample.txt` or enter one URL per line. Compare measures sequential, local parallel and distributed wall-clock time. Run `java -cp out pdc.Smoke` in another terminal for an automated CPU integration check. Stop workers with Ctrl+C.

## Linux
`bash build.sh`; use the same Java commands.

## Distributed demonstration
Copy/build project on two machines on a trusted private lab network. Start each worker with its own LAN IP as second argument, e.g. `java -cp out pdc.Worker 5001 192.168.1.20` (replace with actual IP). Enter both actual host:port pairs in GUI. Allow the chosen ports only on private lab network. Protocol is unauthenticated and unencrypted; never expose it to public internet. Default binding is localhost. Master runs inside GUI process; workers are independent JVMs.

## GitHub upload
Create an empty repository on GitHub (no initial README), invite both teammates as collaborators. Owner runs from root (replace URL):
```powershell
git init -b main
git add .
git commit -m "Add initial integrated project baseline"
git remote add origin https://github.com/YOUR-USERNAME/Distributed-Phishing-URL-Detector.git
git push -u origin main
```
Each teammate clones the same repository, configures their own real Git identity, and creates their branch:
```powershell
git clone https://github.com/YOUR-USERNAME/Distributed-Phishing-URL-Detector.git
cd Distributed-Phishing-URL-Detector
git config user.name "YOUR NAME"
git config user.email "YOUR GITHUB EMAIL"
git switch -c feature/abdullah
```
Use feature/hamza or feature/masroor as appropriate. For each genuine change, build/test then:
```powershell
git add Abdullah
 git commit -m "Describe the actual change"
git push -u origin feature/abdullah
```
Change folder and branch for each owner. Open pull requests; review and use merge commits (not squash) if preserving individual commits is required. After merge, start next task from updated main. Never generate empty commits or misattribute work. See TEAM_PLAN.md.

## Verification and limitations
Smoke test compares all three modes with two local worker JVMs. GUI requires desktop testing and LAN requires separate machines. Repeat comparisons on identical large batches; network overhead and small workloads may make distributed execution slower. No accuracy claim is made. Plain text input (one URL per line); no automatic retry or persistent storage. Java 17 only; no native libraries required.
