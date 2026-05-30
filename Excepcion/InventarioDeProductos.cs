using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace Excepcion
{
    public partial class InventarioDeProductos : Form
    {
        public InventarioDeProductos()
        {
            InitializeComponent();
        }

        private void btnAgregar_Click(object sender, EventArgs e)
        {
            try
            {
                Percedero p = new Percedero();
                p.Nombre = txtProducto.Text;
                p.Stock = int.Parse(txtCantidad.Text);

                if (p.Stock <= 0) throw new Exception("No puedes registrar stock en cero o negativo.");

                ListViewItem fila = new ListViewItem(p.Nombre);
                fila.SubItems.Add(p.Stock.ToString());
                fila.SubItems.Add("En Almacén");
                listView1.Items.Add(fila);
            }
            catch (Exception ex)
            {
                MessageBox.Show("Error de inventario: " + ex.Message);
            }
        }
    }
}
