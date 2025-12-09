/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.clinica_vet.view;

import com.mycompany.clinica_vet.control.Controller;
import java.util.List;
import com.mycompany.clinica_vet.model.Recepcionista;
import com.mycompany.clinica_vet.model.RecepcionistaDAO;
import com.mycompany.clinica_vet.model.Usuario;
/**
 *
 * @author danim
 */
public class RecepcionistaTableModel extends GenericTableModel {

    public RecepcionistaTableModel(List vDados){
        super(vDados, new String[]{"Nome", "Email", "Telefone","Endereço","Salario","Id"});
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
                return Double.class;
            case 5:
                return int.class;

            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Recepcionista recepcionista = (Recepcionista) vDados.get(rowIndex);
        Usuario user = Controller.getUsuarioByRecId(recepcionista.getId());

        switch (columnIndex) {
            case 0:
                return recepcionista.getNome();
            case 1:
                return recepcionista.getEmail();
            case 2:
                return recepcionista.getTelefone();
            case 3:
                return recepcionista.getEndereco();
            case 4:
                return recepcionista.getSalario();
            case 5:
                return user.getDn_id();
       
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }    
    
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Recepcionista recepcionista = (Recepcionista) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0 -> recepcionista.setNome((String)aValue);
            case 1 -> recepcionista.setEmail((String)aValue);
            case 2 -> recepcionista.setTelefone((String)aValue);
            case 3 -> recepcionista.setEndereco((String)aValue);
            case 4 -> recepcionista.setSalario((Double)aValue);

            default -> throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
        
        RecepcionistaDAO.getInstance().update(recepcionista);
    }    
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }      
    
}