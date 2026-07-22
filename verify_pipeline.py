import requests
import sys

WIREMOCK_URL = "http://localhost:8080/graphql"

def test_wiremock_graphql():
    print("[*] Testing WireMock GraphQL Cart Query...")
    payload = {
        "query": "query GetCart { cart { id itemCount subtotal currency } }"
    }
    try:
        response = requests.post(WIREMOCK_URL, json=payload, timeout=5)
        print(f"[*] Response Status Code: {response.status_code}")
        print(f"[*] Response Body: {response.text}")
        
        if response.status_code == 200:
            data = response.json().get("data", {}).get("cart", {})
            if data.get("id") == "cart_101":
                print("[+] SUCCESS: Pipeline successfully verified! WireMock returned expected cart mock.")
                return True
        print("[-] FAILURE: Response did not match expected mock payload.")
        return False
    except Exception as e:
        print(f"[-] ERROR: Failed to connect to WireMock container: {e}")
        return False

if __name__ == "__main__":
    success = test_wiremock_graphql()
    sys.exit(0 if success else 1)
