using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using static System.Windows.Forms.DataFormats;

namespace Excepcion
{
    public partial class Menu : Form
    {
        public Menu()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            RegistroDeEstudiantes registroDeEstudiantes = new RegistroDeEstudiantes();
            registroDeEstudiantes.ShowDialog();
        }

        private void button2_Click(object sender, EventArgs e)
        {
            InventarioDeProductos inventarioDeProductos = new InventarioDeProductos();
            inventarioDeProductos.ShowDialog();
        }

        private void button3_Click(object sender, EventArgs e)
        {
            VentaDeBoletos ventaDeBoletos = new VentaDeBoletos();
            ventaDeBoletos.ShowDialog();
        }

        private void button4_Click(object sender, EventArgs e)
        {
            RegistroDeCreditos registroDeCreditos = new RegistroDeCreditos();
            registroDeCreditos.ShowDialog();
        }

        private void btnControl_Click(object sender, EventArgs e)
        {
            ControlDeEquipaje controlDeEquipaje = new ControlDeEquipaje();
            controlDeEquipaje.ShowDialog();
        }
    }
}
