package mx.taller.cuentas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter
@Setter
@Table(name = "sucursal")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "clave", unique = true)
    private String clave;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "ciudad", length = 200)
    private String ciudad;

    public Sucursal(String clave, String nombre, String ciudad) {
        this.clave = clave;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }
}