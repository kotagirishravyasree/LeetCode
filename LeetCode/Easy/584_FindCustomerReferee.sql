-- Problem Link : https://leetcode.com/problems/find-customer-referee/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
select name from customer where referee_id!=2 or referee_id is null;

