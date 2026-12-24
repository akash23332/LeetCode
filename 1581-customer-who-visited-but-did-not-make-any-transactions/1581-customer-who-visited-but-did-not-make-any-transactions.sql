# Write your MySQL query statement below

Select Visits.customer_id , count(Visits.visit_id) as count_no_trans from Visits left Join Transactions ON Visits.visit_id=Transactions.visit_id
where transaction_id IS NULL GROUP BY customer_id;