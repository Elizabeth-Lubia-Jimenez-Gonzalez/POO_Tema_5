using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace Excepcion
{
    public partial class ControlDeEquipaje : Form
    {
        public ControlDeEquipaje()
        {
            InitializeComponent();
        }

        private void btnAgregar_Click(object sender, EventArgs e)
        {
            try
            {
                if (string.IsNullOrEmpty(txtName.Text))
                {
                    MessageBox.Show("Por favor, ingrese el nombre del pasajero.", "Campo vacío", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                    return;
                }
                Pasajero p = new Pasajero();
                Equipaje eq = new Equipaje();

                p.Nombre = txtName.Text;
                eq.Peso = double.Parse(txtPeso.Text);

                ListViewItem fila = new ListViewItem(p.Nombre);

                fila.SubItems.Add(eq.Peso.ToString("N1") + " kg");

                if (eq.Peso > 23.0)
                {
                    fila.SubItems.Add("Sobrepeso (Aplica Cargo)");
                }
                else
                {
                    fila.SubItems.Add("Permitido");
                }
                listEquipaje.Items.Add(fila);

                txtName.Clear();
                txtPeso.Clear();
                txtName.Focus();
            }
            catch (Exception)
            {
                MessageBox.Show("Error: El peso de la maleta debe ser un número decimal válido (Ej: 15.5 o 20).", "Error de formato", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}

