package gt.edu.umg.mapper;

import gt.edu.umg.core.entities.Dtos.Request.PacienteRequestDto;
import gt.edu.umg.core.entities.Dtos.Response.PacienteResponseDto;
import gt.edu.umg.core.entities.Paciente;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-25T16:49:01-0600",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class PacienteMapperImpl implements PacienteMapper {

    @Override
    public Paciente toEntity(PacienteRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Paciente paciente = new Paciente();

        paciente.setNombre( dto.nombre() );
        paciente.setApellido( dto.apellido() );
        paciente.setDpi( dto.dpi() );
        paciente.setTelefono( dto.telefono() );
        paciente.setCorreo( dto.correo() );
        paciente.setFechaNacimiento( dto.fechaNacimiento() );

        paciente.setActivo( true );

        return paciente;
    }

    @Override
    public PacienteResponseDto toDto(Paciente entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String nombre = null;
        String apellido = null;
        String dpi = null;
        String telefono = null;
        String correo = null;
        LocalDate fechaNacimiento = null;
        Boolean activo = null;

        id = entity.getId();
        nombre = entity.getNombre();
        apellido = entity.getApellido();
        dpi = entity.getDpi();
        telefono = entity.getTelefono();
        correo = entity.getCorreo();
        fechaNacimiento = entity.getFechaNacimiento();
        activo = entity.getActivo();

        Integer edad = calcularEdad(entity.getFechaNacimiento());

        PacienteResponseDto pacienteResponseDto = new PacienteResponseDto( id, nombre, apellido, dpi, telefono, correo, fechaNacimiento, edad, activo );

        return pacienteResponseDto;
    }
}
