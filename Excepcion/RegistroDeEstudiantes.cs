namespace Excepcion
{
    public partial class RegistroDeEstudiantes : Form
    {
        public RegistroDeEstudiantes()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            try
            {
                Estudiante miEstudiante = new Estudiante();
                miEstudiante.Nombre = txtNombre.Text;
                miEstudiante.Edad = int.Parse(txtEdad.Text);

                if (miEstudiante.Edad < 15) throw new Exception(" ¡ERROR! Solo estudiantes mayores de 15 años.");

                ListViewItem fila = new ListViewItem(miEstudiante.Nombre);
                fila.SubItems.Add(miEstudiante.Edad.ToString());
                fila.SubItems.Add("Admitido");
                listView1.Items.Add(fila);
            }
            catch (FormatException)
            {
                MessageBox.Show("Error: La edad debe ser un número entero.");
            }
            catch (Exception ex)
            {
                MessageBox.Show(ex.Message);
            }
        }
    }
}
