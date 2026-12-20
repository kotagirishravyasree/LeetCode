-- Problem Link : https://leetcode.com/problems/invalid-tweets/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
select tweet_id from tweets where char_length(content)>15;
