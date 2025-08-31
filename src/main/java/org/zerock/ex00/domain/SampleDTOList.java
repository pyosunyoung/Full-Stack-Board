package org.zerock.ex00.domain;


import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data //getter setter 쓰기 위함
public class SampleDTOList {

    private List<SampleDTO> list = new ArrayList<>();
}
