package com.ddugky.fieldVarification.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentItem 
{
	@JsonProperty("label")
    private String docLabel;

    @JsonProperty("value")
    private String base64;
}
