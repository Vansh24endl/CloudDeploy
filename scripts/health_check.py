#!/usr/bin/env python3
import sys
import urllib.request

URL = sys.argv[1] if len(sys.argv) > 1 else "http://localhost:8080/health"
try:
    with urllib.request.urlopen(URL, timeout=5) as response:
        body = response.read().decode("utf-8")
        print(f"HTTP {response.status}: {body}")
        sys.exit(0 if response.status == 200 and '"UP"' in body else 1)
except Exception as exc:
    print(f"HEALTH CHECK FAILED: {exc}")
    sys.exit(1)
