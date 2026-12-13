package com.vikki.ownproject.config;

import java.util.ArrayList;
import java.util.List;

import com.vikki.ownproject.entity.Employee;

public class Testing  implements  Comparable<Testing>{
    int id;
    String name;
    Testing(int id,String name){
        this.id =id;
        this.name=name;
    }

   
    @Override
    public int compareTo(Testing arg0) {
        return Integer.compare(this.id, arg0.id);
    }
    
}
