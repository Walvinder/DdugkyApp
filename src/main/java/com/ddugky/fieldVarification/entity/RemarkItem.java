package com.ddugky.fieldVarification.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RemarkItem {
    private String section;
    private String requirement;
    private String remark;
    private List<AttachmentItem> attachments;
}
