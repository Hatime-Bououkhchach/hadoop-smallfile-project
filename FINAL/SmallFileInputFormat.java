package com.hatime;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.InputSplit;
import org.apache.hadoop.mapreduce.RecordReader;
import org.apache.hadoop.mapreduce.TaskAttemptContext;
import org.apache.hadoop.mapreduce.lib.input.CombineFileInputFormat;
import org.apache.hadoop.mapreduce.lib.input.CombineFileRecordReader;
import org.apache.hadoop.mapreduce.lib.input.CombineFileSplit;
import java.io.IOException;

public class SmallFileInputFormat extends CombineFileInputFormat<Text, Text> {

    @Override
    protected long getFormatMaxSplitSize(org.apache.hadoop.mapreduce.JobContext context) {
        return 128 * 1024 * 1024; // 128 MB
    }

    @Override
    public RecordReader<Text, Text> createRecordReader(InputSplit split, TaskAttemptContext context) throws IOException {
        return new CombineFileRecordReader<>((CombineFileSplit) split, context, SmallFileRecordReader.class);
    }
}