# Delivery Optimization System

## Problem Statement
basically this  project solves a real world logistics delivery optimization problem.
where the  dataset of 43,739 Amazon delivery orders and the objective of this is to 
 Assign a priority to each delivery based on its category such as medicines,food ,cosmetics etc
 Calculate the actual distance using GPS coordinates since in my dataset they is no distanve i have taken the lagtitude and longitude
 Distribute all deliveries across 3 agents
Ensure each agent gets a nearly equal total distance

## dataset
 Source: Kaggle - Amazon Delivery Dataset
 Total Records: 43,739

## my approach
### priority assignment
( Ultra-High/High/Low) i have setted this priority to the certain things based on my pov of how i wanted the things to be arrived based upon the category

### distance calculation
 so here for the case of distance calculation i have used the Haversine formula beacuse in the dataset that i have used doesnt have the street address and only has latitude and logitude and snice the earth is in round shape i thought that calculating normal straight line would lead to inacurrate result so inorder to consider the curves of the earth this formula is used

### agent assignment
and for the case of the agent assignment i have used the Greedy algorithm 
and the reason is for each delivery currently which agent has the less total distance the current delivery would be assined to them so that at the end the 3 agents has the same workload 

## how to run
in the fresh terminal start with
1. javac DeliveryOptimizer.java
then
2. java DeliveryOptimizer

## output
 delivery_plan.txt

## tech stack
 Java
 Kaggle Dataset