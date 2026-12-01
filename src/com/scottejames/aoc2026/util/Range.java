package com.scottejames.aoc2026.util;


import java.util.HashSet;
import java.util.Set;

public class Range implements Comparable<Range>{
    Long lower;
    Long upper;

    public Range(Long lower, Long upper) {
        this.lower = lower;
        this.upper = upper;
    }
    public boolean contains(Long value){
        return value >= lower && value <= upper;
    }
    public boolean overlaps(Range other){
        return this.lower <= other.upper && this.upper >= other.lower;
    }
    public Range merge(Range other){
        return new Range(Math.min(this.lower,other.lower),Math.max(this.upper,other.upper));
    }
    public Long size(){
        return upper - lower + 1;
    }

    public Set<Long> contents(){
        Set<Long> result = new HashSet<>();
        for (Long l = lower;l<=upper; l++){
            result.add(l);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Range{" +
                "lower=" + lower +
                ", upper=" + upper +
                '}';
    }

    @Override
    public int compareTo(Range other) {
         return Long.compare(this.lower, other.lower);
    }
}
