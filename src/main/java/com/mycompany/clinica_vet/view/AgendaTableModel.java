package com.mycompany.clinica_vet.view;

import java.util.List;
import java.time.LocalDateTime;
import com.mycompany.clinica_vet.model.Consulta;
import com.mycompany.clinica_vet.model.ConsultaDAO;
import com.mycompany.clinica_vet.model.ClienteDAO;
import com.mycompany.clinica_vet.model.AnimalDAO;
import com.mycompany.clinica_vet.model.MedicoVeterinarioDAO;
import com.mycompany.clinica_vet.model.Animal;
import com.mycompany.clinica_vet.model.Cliente;
import com.mycompany.clinica_vet.model.MedicoVeterinario;
import java.time.format.DateTimeFormatter;

/**
 * Classe para o modelo da tabela de Agenda.
 */
public class AgendaTableModel extends GenericTableModel {

    public AgendaTableModel(List vDados) {
        super(vDados, new String[]{"Data", "NomeDono", "NomePet", "Veterinario", "Valor", "ConsultaId"});
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0:
                return LocalDateTime.class;  // Data/Hora da consulta
            case 1:
                return String.class;  // Nome do dono
            case 2:
                return String.class;  // Nome do pet
            case 3:
                return String.class;  // Nome do veterinário
            case 4:
                return Double.class;  // Valor da consulta
            case 5:
                return Integer.class;  // ID da consulta
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Consulta consulta = (Consulta) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return consulta.getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            case 1:
                // Retorna o nome do dono do animal associado à consulta
                Cliente cliente = ClienteDAO.getInstance().retrieveById(AnimalDAO.getInstance().retrieveById(consulta.getAnimalId()).getDonoId());
                return cliente != null ? cliente.getNome() : "Desconhecido";
            case 2:
                // Retorna o nome do animal
                Animal animal = AnimalDAO.getInstance().retrieveById(consulta.getAnimalId());
                return animal != null ? animal.getNome() : "Desconhecido";
            case 3:
                // Retorna o nome do veterinário associado à consulta
                MedicoVeterinario vet = MedicoVeterinarioDAO.getInstance().retrieveById(consulta.getVeterinarioId());
                return vet != null ? vet.getNome() : "Desconhecido";
            case 4:
                return consulta.getValor();
            case 5:
                return consulta.getId();
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Consulta consulta = (Consulta) vDados.get(rowIndex);

        switch (columnIndex) {
            case 0:
                consulta.setDataHora((LocalDateTime) aValue);
                break;
            case 1:
                // Atualiza o ID do dono (cliente)
                consulta.setAnimalId((int) aValue);
                break;
            case 2:
                // Atualiza o ID do animal
                consulta.setAnimalId((int) aValue);
                break;
            case 3:
                // Atualiza o ID do veterinário
                consulta.setVeterinario((int) aValue);
                break;
            case 4:
                consulta.setValor((Double) aValue);
                break;
            case 5:
                consulta.setId((int) aValue);
                break;
            default:
                throw new IndexOutOfBoundsException("columnIndex out of bounds");
        }

        // Atualiza a consulta no banco
        ConsultaDAO.getInstance().update(consulta);
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Define que as células não são editáveis
    }
}
