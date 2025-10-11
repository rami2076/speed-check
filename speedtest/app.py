from flask import Flask, Response
import subprocess

app = Flask(__name__)

@app.route("/speedtest", methods=["GET"])
def run_speedtest():
    result = subprocess.check_output(["speedtest-cli", "--json"])
    return Response(result, mimetype="application/json")

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=8080)
