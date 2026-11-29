# Team development plan
The included baseline is shared starter code, not 1,000 completed contributions. Each member should implement, test and document real improvements in their own branch. Targets include the initial commit and merge commits if the instructor counts them; confirm counting rules.

| Phase | Abdullah | Hamza | Masroor |
|---|---:|---:|---:|
| Setup and contracts |20|20|20|
| Basic improvements |60|60|60|
| Main features |100|100|100|
| Integration |60|60|60|
| Tests and fixes |50|50|50|
| Documentation and finalization |44|43|43|
| Target |334|333|333|

1. All: build baseline and agree on protocol and six feature weights.
2. Abdullah: endpoint validation, configurable timeouts, worker health, retries, load balancing, protocol tests, LAN setup. Keep Master.scan signature stable or coordinate changes.
3. Hamza: feature unit tests, URI edge cases, labelled dataset evaluation, parallel CPU implementation, sequential/parallel parity tests, batch benchmarks and error handling. Keep Detector and Gpu contracts stable.
4. Masroor: CSV parsing, GUI validation, progress, export, charts, benchmark repetitions, datasets and integration tests. Call Master.scan asynchronously.
5. Integrate frequently via pull requests; each owner reviews dependent changes. Test local sequential and parallel modes, then distributed workers on separate computers.
6. Record real timings, screenshots, limitations and contribution history. Do not fabricate results or commits.
