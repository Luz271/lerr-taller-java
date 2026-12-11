package mx.taller.cuentas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter

@Table(name = "sucursal")
public class Sucursal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter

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