# Port Scanner (Java)

A simple TCP port scanner written in Java, built from scratch to learn how networking and port scanning work (a mini `nmap`).

## How it works

For each port, the scanner tries to open a TCP connection with a timeout and reads the result:

| Result | What happened | Meaning |
| --- | --- | --- |
| **Open** | The connection succeeded | A service is listening on this port |
| **Closed** | The host refused the connection (`ConnectException`) | Nothing is listening |
| **Filtered** | No answer before the timeout (`SocketTimeoutException`) | A firewall is probably dropping the packets |

## Features

- Quick scan: ports 1 to 1023 (well-known ports)
- Full scan: ports 1 to 65535
- Shows the likely service for each open port (22 → SSH, 80 → HTTP, 443 → HTTPS…)
- Summary at the end: number of open, closed and filtered ports
- Unexpected errors (invalid IP, no network…) stop the scan with a clear message

## Usage

Requirements: Java 17 or later.

```bash
javac -d out src/PortScanner.java
java -cp out PortScanner
```

Then enter the target IP address and choose the scan type.

To test it locally, start a small web server in another terminal, then scan `127.0.0.1`:

```bash
python3 -m http.server 8000
```

Port 8000 should appear as open.

## Roadmap

- [x] Scan a single port (open / closed / filtered)
- [x] Scan a range of ports with a summary
- [x] Refactor the scan loop into a reusable method
- [x] Show the likely service for each open port (22 → SSH, 80 → HTTP…)
- [ ] Multithreading to scan many ports in parallel
- [ ] Command-line arguments (target, port range, timeout)

## Legal notice

Only scan machines you own or have explicit permission to test. Scanning systems without authorization may be illegal.

## Author

Enzo Buchaillat, BUT Informatique student, learning cybersecurity (pentest).