# flask-demo

A small Flask service to watch with [Lupa](https://github.com/uselupa/lupa). It has two faults on purpose:

- VIP orders get far too much discount.
- An unknown coupon fails without saying which one.

You need Python 3.12 or newer.

## Run it

```bash
pip install flask
flask --app app run --port 8000
```

To watch it, put `lupa run` in front of the same command:

```bash
/path/to/lupa-agent/lupa run --app shop flask --app app run --port 8000
```

## See the first fault

```bash
curl -X POST localhost:8000/orders -H 'content-type: application/json' \
     -d '{"customer_id": "VIP-7", "unit_price": 40, "quantity": 5, "email": "a@example.com"}'
```

The answer is `{"id": 1, "total": 80.0}`. Five pieces at 40 are 200, so 120 was taken off. Watch the lines of
`price` to see why.

## See the second fault

```bash
curl -X POST localhost:8000/orders -H 'content-type: application/json' \
     -d '{"customer_id": "A-1", "unit_price": 10, "quantity": 1, "email": "a@example.com", "coupon": "WELC0ME5"}'
```

The answer is only `{"error": "unknown coupon"}` with status 422. Press "Catch errors in this class" on `app`
in Lupa and send it again: the captured `code` shows a zero instead of an O.
