/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_vet.view;

import java.util.List;
import com.mycompany.clinica_vet.model.MedicoVeterinarioDAO;
import com.mycompany.clinica_vet.model.MedicoVeterinario;
import com.mycompany.clinica_vet.control.Controller;
import com.mycompany.clinica_vet.model.Usuario;

/**
 *
 * @author danim
 */
public class VeterinarioTableModel extends GenericTableModel {

    public VeterinarioTableModel(List vDados){
        super(vDados, new String[]{"Nome","Especialidade", "Email", "Telefone","Salario","Log_Id"});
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
                return String.class;
           case 5:
                return Double.class;
            case 6:
                return int.class;

            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        MedicoVeterinario medico = (MedicoVeterinario) vDados.get(rowIndex);
        Usuario user = Controller.getUsuarioByVetId(medico.getId());
        
        switch (columnIndex) {
            case 0:
                return medico.getNome();
            case 1:
                return medico.getEspecialidade();
            case 2:
                return medico.getEmail();
            case 3:
                return medico.getTelefone();
            case 4:
                return medico.getSalario();
            case 5:
                return user != null ? user.getDn_id() : null;
       
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }    
    
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        MedicoVeterinario medico = (MedicoVeterinario) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0 -> medico.setNome((String)aValue);
            case 1 -> medico.setEspecialidade((String)aValue);
            case 2 -> medico.setEmail((String)aValue);
            case 3 -> medico.setTelefone((String)aValue);
            case 4 -> medico.setSalario((Double)aValue);
            default -> throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
        
        MedicoVeterinarioDAO.getInstance().update(medico);
    }    
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }      
    
}