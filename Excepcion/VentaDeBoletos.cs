using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace Excepcion
{
    public partial class VentaDeBoletos : Form
    {
        public VentaDeBoletos()
        {
            InitializeComponent();
        }

        private void btnAgregar_Click(object sender, EventArgs e)
        {
            try
            {
                BoletoVip b = new BoletoVip();
                b.Destino = txtDestino.Text;
                b.Precio = double.Parse(txtPrecio.Text);

                double total = b.Precio * 1.16;

                ListViewItem fila = new ListViewItem(b.Destino);
                fila.SubItems.Add(b.Precio.ToString("C"));
                fila.SubItems.Add(total.ToString("C"));
                listView1.Items.Add(fila);
            }
            catch (Exception)
            {
                MessageBox.Show("Error: El precio debe ser un número decimal válido.");
            }
        }
    }
}
