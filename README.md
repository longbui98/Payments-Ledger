Project simulates small Payments Ledger APIs

<img width="1000" height="686" alt="Screenshot 2025-10-06 at 8 36 34 PM" src="https://github.com/user-attachments/assets/7efcca9b-9785-4dd8-8868-6f00869644fc" />

We have three API:

(1) POST: /accounts
We will save new record in database first, then we will update record into cache

(2) GET: /accounts/{accountId}
We will check in cache first, if data is already exists in cache, return it to client. Else, we will get data directly from database, then update into cache

(3) POST: /transactions
We will check data from database to verify whether account wants to transfer and account will be received funds are already exists or not.
Then, we will update data after transfer for both accounts. Finally, update into cache.
