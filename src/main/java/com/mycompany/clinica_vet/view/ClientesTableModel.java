package com.mycompany.clinica_vet.view;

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
public class ClientesTableModel extends GenericTableModel {

    public ClientesTableModel(List vDados){
        super(vDados, new String[]{"Nome","Endereço", "Email", "Telefone","Id"});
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
                return String.class;
            case 4:
                return int.class;

            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Cliente cliente = (Cliente) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return cliente.getNome();
            case 1:
                return cliente.getEndereco();
            case 2:
                return cliente.getEmail();
            case 3:
                return cliente.getTelefone();
            case 4:
                return cliente.getId();
       
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }    
    
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Cliente cliente = (Cliente) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0 -> cliente.setNome((String)aValue);
            case 1 -> cliente.setEndereco((String)aValue);
            case 2 -> cliente.setEmail((String)aValue);
            case 3 -> cliente.setTelefone((String)aValue);
            default -> throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
        
        ClienteDAO.getInstance().update(cliente);
    }    
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }      
    
}
