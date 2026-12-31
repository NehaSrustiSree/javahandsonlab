import base64
import hashlib
import hmac
import json
import os
import sys
import time


def encode_segment(value):
    raw = json.dumps(value, separators=(",", ":"), sort_keys=True).encode("utf-8")
    return base64.urlsafe_b64encode(raw).rstrip(b"=").decode("ascii")


def main():
    if len(sys.argv) != 3:
        raise SystemExit("Usage: python scripts/mint-demo-token.py <username> <ADMIN|FACULTY|STUDENT>")
    username, role = sys.argv[1], sys.argv[2].upper()
    if role not in {"ADMIN", "FACULTY", "STUDENT"}:
        raise SystemExit("Role must be ADMIN, FACULTY, or STUDENT")
    secret = os.environ.get("JWT_SECRET", "").encode("utf-8")
    if len(secret) < 32:
        raise SystemExit("Set JWT_SECRET to at least 32 UTF-8 bytes")

    now = int(time.time())
    header = encode_segment({"alg": "HS256", "typ": "JWT"})
    claims = encode_segment({
        "iss": "handsonlab-local",
        "sub": username,
        "roles": [role],
        "iat": now,
        "exp": now + 900,
    })
    message = f"{header}.{claims}".encode("ascii")
    signature = base64.urlsafe_b64encode(hmac.new(secret, message, hashlib.sha256).digest())
    print(f"{header}.{claims}.{signature.rstrip(b'=').decode('ascii')}")


if __name__ == "__main__":
    main()
