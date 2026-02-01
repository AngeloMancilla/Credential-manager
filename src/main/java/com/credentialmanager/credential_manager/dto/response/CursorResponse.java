package com.credentialmanager.credential_manager.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursorResponse<T> {

    private List<T> data;
    private Long nextCursor;
    private boolean hasNext;

}
