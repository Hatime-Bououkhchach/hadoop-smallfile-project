package com.hatime;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.InputSplit;
import org.apache.hadoop.mapreduce.RecordReader;
import org.apache.hadoop.mapreduce.TaskAttemptContext;
import org.apache.hadoop.mapreduce.lib.input.CombineFileSplit;

import java.io.IOException;

public class SmallFileRecordReader extends RecordReader<Text, Text> {

    private CombineFileSplit split;
    private TaskAttemptContext context;
    private int currentIndex = 0;
    private Text key = new Text();
    private Text value = new Text();

    public SmallFileRecordReader(CombineFileSplit split, TaskAttemptContext context, Integer index) {
        this.split = split;
        this.context = context;
        this.currentIndex = index;
    }

    @Override
    public void initialize(InputSplit split, TaskAttemptContext context) {
        // Rien à faire ici pour cette version simplifiée
    }

    @Override
    public boolean nextKeyValue() throws IOException {
        if (currentIndex >= split.getNumPaths()) {
            return false;
        }

        Path filePath = split.getPath(currentIndex);
        key.set(filePath.getName());

        // Lecture simplifiée du contenu
        value.set("Contenu de " + filePath.getName() + " - Test CombineFileInputFormat");

        currentIndex++;
        return true;
    }

    @Override
    public Text getCurrentKey() {
        return key;
    }

    @Override
    public Text getCurrentValue() {
        return value;
    }

    @Override
    public float getProgress() {
        return (currentIndex * 1.0f) / split.getNumPaths();
    }

    @Override
    public void close() {
        // Rien à fermer
    }
}