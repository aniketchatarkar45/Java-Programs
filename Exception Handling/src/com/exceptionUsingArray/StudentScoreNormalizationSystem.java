package com.exceptionUsingArray;

import java.util.*;

@FunctionalInterface
interface ScoreRule 
{
    public boolean isValid(int score);
}

class ScoreProcessor
{
    public void normalize(int[] scores, ScoreRule rule) throws IllegalAccessException
    {
        for(int i=0; i<scores.length; i++)
        {
            if(!rule.isValid(scores[i]))
            {
                throw new IllegalAccessException("Error: Invalid score detected");
            }
        }

        IO.println("Normalization completed");
    }
}

public class StudentScoreNormalizationSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            int size = sc.nextInt();

            int scores[] = new int[size];
            for(int i=0; i<scores.length; i++)
            {
                scores[i] = sc.nextInt();
            }

            ScoreRule rule = score -> score >=0 && score <= 100;

            ScoreProcessor score = new ScoreProcessor();

            score.normalize(scores, rule);
        }
        catch(IllegalAccessException e)
        {
            IO.println(e.getMessage());
        }
    }
}

