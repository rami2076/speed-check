FROM python:3

RUN pip install flask speedtest-cli

WORKDIR /app
COPY app.py /app

CMD ["python", "app.py"]
