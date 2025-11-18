package com.flinkmastery;

public final class WordCount{
    public String word;
    public int count;

    public WordCount() {}

    public WordCount(String word, int count) {
        this.word = word;
        this.count = count;
    }
    
    public String getWord() {
        return this.word;
    }
    public int getCount() {
        return this.count;
    }
    
    @Override
    public String toString() {
        return "WordCount{word='" + word + "', count=" + count + "}";
    }
}
