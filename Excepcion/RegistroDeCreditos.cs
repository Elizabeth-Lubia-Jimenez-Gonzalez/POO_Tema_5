using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using static System.Windows.Forms.VisualStyles.VisualStyleElement;

namespace Excepcion
{
    public partial class RegistroDeCreditos : Form
    {
        public RegistroDeCreditos()
        {
            InitializeComponent();
        }

        private void btnAgregar_Click(object sender, EventArgs e)
        {
            try
            {
                Materia m = new Materia();
                Curso c = new Curso();

                m.Nombre = txtMateria.Text;
                c.Creditos = int.Parse(txtCreditos.Text);

                ListViewItem fila = new ListViewItem(m.Nombre);

                fila.SubItems.Add(c.Creditos.ToString());

                if (c.Creditos > 5)
                {
                    fila.SubItems.Add("Crédito Alto");
                }
                else
                {
                    fila.SubItems.Add("Normal");
                }
                listView1.Items.Add(fila);
                txtMateria.Clear();
                txtCreditos.Clear();
                txtMateria.Focus();
            }
            catch (Exception)
            {
                MessageBox.Show("Error: Los créditos deben ser un número entero válido.", "Error de entrada", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}

