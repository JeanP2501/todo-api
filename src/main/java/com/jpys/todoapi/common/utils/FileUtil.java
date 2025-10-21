package com.jpys.todoapi.common.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.common.exception.constants.Constantes;



public final class FileUtil {
	
	private FileUtil() {}
	
	/**
	 * 
	 * @param directorio: BASE_PATH / path_file
	 */
	public static void eliminarDirectorio(String directorio) {
		File existingImageFile = new File(directorio);
		if (existingImageFile.exists()) {
			existingImageFile.delete();			
		}
	}
	
	public static void crearDirectorio(File directorio) {
		if(!directorio.exists()) {
//			if(!directorio.mkdirs())
//				throw new ProcessException("Ha ocurrido un problema al crear directorio.");
		}
	}
	
    // BASEPATH : RUTA_OPORTUNIDAD  
	public static String guardarArchivo(MultipartFile file, Integer idEntity, String basePath) throws IOException{
		MultipartFile source = file;
		String originalFilename  = source.getOriginalFilename();
		String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
		byte[] bytesFile = source.getBytes();
		String nombreGenerado = idEntity.toString() + StringUtil.nombreAleatorio(10) + DateUtil.fechaHoraActual();
		Path path = Paths.get(basePath + nombreGenerado + "." + extension);
		File directorio = new File(basePath);
		crearDirectorio(directorio);
		Files.write(path, bytesFile);
		return nombreGenerado + "." + extension;
	}
	

	/**
	 * Validar si la extension es valida según la lista de extensiones enviada
	 * @return true si la extension es valida, cualquier otro false.
	 */
	public static boolean esExtensionPermitida(List<String> extensionesPermitidas, String nombreOriginalFile) {
		Set<String> EXTENSIONES_PERMITIDAS = new HashSet<>(extensionesPermitidas);
		String extension = StringUtil.obtenerExtension(nombreOriginalFile);
		if(!EXTENSIONES_PERMITIDAS.contains(extension))
			return false;
		return true;
	}
	
	/*
	 * Verifica si el texto existe en la lista
	 */
	public static boolean existeEnLista(List<String> listaTexto, String textoAValidar) {
		Set<String> LISTA_STRING = new HashSet<>(listaTexto);
		if(!LISTA_STRING.contains(textoAValidar))
			return false;
		return true;
	}
	
	/** 
	 * Verifica si el archivo existe y no es un directorio
	 */
    public static boolean existeArchivo(File file) {
        return file.exists() && !file.isDirectory();
    }
    
    /**
     * Retorna true si el valor está dentro del limite de carga por archivo
     */
    public static boolean limitePermitido(Long sizeFile, boolean isDoc) {
    	if(isDoc)
    		return sizeFile >= Constantes.MAX_SIZE_DOC;
		else
    		return sizeFile >= Constantes.MAX_SIZE_IMG;
    }
    
    /**
     * Retorna true si existe solo 1 "." punto en el nombre del archivo, para cualquier otro es false
     */
    public static boolean tieneUnSoloSeparadorDeExtension(String nombreArchivo) {
    	long cantidadPuntos = nombreArchivo.chars().filter(ch -> ch == '.').count();
    	return cantidadPuntos == 1; 
    }

}
