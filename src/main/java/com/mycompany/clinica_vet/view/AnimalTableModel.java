package com.mycompany.clinica_vet.view;

import com.mycompany.clinica_vet.model.Animal;
import com.mycompany.clinica_vet.model.AnimalDAO;
import java.util.List;
import java.time.LocalDateTime;
import com.mycompany.clinica_vet.model.Consulta;
import com.mycompany.clinica_vet.model.ConsultaDAO;
import com.mycompany.clinica_vet.model.Cliente;
import com.mycompany.clinica_vet.model.ClienteDAO;


/**
 *
 * @author Prof. Dr. Plinio Vilela - prvilela@unicamp.br
 */
public class AnimalTableModel extends GenericTableModel {

    public AnimalTableModel(List vDados){
        super(vDados, new String[]{"Nome","Especie", "Raça", "Idade"});
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0:
                return String.class;
            case 1:
                return String.class;
            case 2:
                return String.class;
            case 3:
                return int.class;


            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Animal cliente = (Animal) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return cliente.getNome();
            case 1:
                return cliente.getEspecie();
            case 2:
                return cliente.getRaca();
            case 3:
                return cliente.getIdade();
       
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }    
    
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Animal animal = (Animal) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0 -> animal.setNome((String)aValue);
            case 1 -> animal.setEspecie((String)aValue);
            case 2 -> animal.setRaca((String)aValue);
            case 3 -> animal.setIdade((int)aValue);
            default -> throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
        
        AnimalDAO.getInstance().update(animal);
    }    
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }      
    
}
