package com.jpys.todoapi.modules.cargamasiva.model.response;

import java.util.UUID;

import com.jpys.todoapi.modules.cargamasiva.enums.UploadStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CargaMasivaResponse {

	private Integer id;
	private UUID uploadUUID;
	private UploadStatus estadoCarga;
	private String message;
	
}
