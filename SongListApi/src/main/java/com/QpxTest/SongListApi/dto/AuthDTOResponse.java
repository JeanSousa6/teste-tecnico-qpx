package com.QpxTest.SongListApi.dto;

public record AuthDTOResponse(
        String token,
        String tipo,
        long expiraEm,
        String login
) {
}
