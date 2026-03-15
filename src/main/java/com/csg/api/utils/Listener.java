package com.csg.api.utils;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;

import java.util.ArrayList;
import java.util.List;

public class Listener<T> extends AnalysisEventListener<T> {

    private final List<T> cachedDataList = new ArrayList<>();

    @Override
    public void invoke(T data, AnalysisContext analysisContext) {
        cachedDataList.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {

    }

    public List<T> getDataList(){
        return cachedDataList;
    }
}
