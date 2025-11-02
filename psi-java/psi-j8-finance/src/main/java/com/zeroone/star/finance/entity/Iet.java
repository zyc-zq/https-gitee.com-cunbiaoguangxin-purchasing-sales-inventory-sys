package com.zeroone.star.finance.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;

@Setter
@Getter
@TableName("iet")
public class Iet implements Serializable {

  private String id;
  private String name;
  private Integer type;
  private Integer sort;
  private String data;


}
