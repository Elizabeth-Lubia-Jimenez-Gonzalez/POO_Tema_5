namespace Excepcion
{
    partial class RegistroDeCreditos
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            label1 = new Label();
            label2 = new Label();
            txtMateria = new TextBox();
            txtCreditos = new TextBox();
            btnAgregar = new Button();
            listView1 = new ListView();
            columnHeader1 = new ColumnHeader();
            columnHeader2 = new ColumnHeader();
            columnHeader3 = new ColumnHeader();
            label3 = new Label();
            label4 = new Label();
            SuspendLayout();
            // 
            // label1
            // 
            label1.AutoSize = true;
            label1.Location = new Point(110, 122);
            label1.Name = "label1";
            label1.Size = new Size(60, 20);
            label1.TabIndex = 0;
            label1.Text = "Materia";
            // 
            // label2
            // 
            label2.AutoSize = true;
            label2.Location = new Point(110, 221);
            label2.Name = "label2";
            label2.Size = new Size(64, 20);
            label2.TabIndex = 1;
            label2.Text = "Creditos";
            // 
            // txtMateria
            // 
            txtMateria.Location = new Point(233, 122);
            txtMateria.Name = "txtMateria";
            txtMateria.Size = new Size(125, 27);
            txtMateria.TabIndex = 2;
            // 
            // txtCreditos
            // 
            txtCreditos.Location = new Point(233, 218);
            txtCreditos.Name = "txtCreditos";
            txtCreditos.Size = new Size(125, 27);
            txtCreditos.TabIndex = 3;
            // 
            // btnAgregar
            // 
            btnAgregar.Location = new Point(250, 333);
            btnAgregar.Name = "btnAgregar";
            btnAgregar.Size = new Size(94, 29);
            btnAgregar.TabIndex = 4;
            btnAgregar.Text = "Agregar";
            btnAgregar.UseVisualStyleBackColor = true;
            btnAgregar.Click += btnAgregar_Click;
            // 
            // listView1
            // 
            listView1.Columns.AddRange(new ColumnHeader[] { columnHeader1, columnHeader2, columnHeader3 });
            listView1.Location = new Point(427, 108);
            listView1.Name = "listView1";
            listView1.Size = new Size(346, 235);
            listView1.TabIndex = 5;
            listView1.UseCompatibleStateImageBehavior = false;
            listView1.View = View.Details;
            // 
            // columnHeader1
            // 
            columnHeader1.Text = "Materia";
            // 
            // columnHeader2
            // 
            columnHeader2.Text = "Creditos";
            // 
            // columnHeader3
            // 
            columnHeader3.Text = "Alerta";
            // 
            // label3
            // 
            label3.AutoSize = true;
            label3.ForeColor = Color.IndianRed;
            label3.Location = new Point(233, 248);
            label3.Name = "label3";
            label3.Size = new Size(114, 20);
            label3.TabIndex = 6;
            label3.Text = "Numero Entero!";
            // 
            // label4
            // 
            label4.AutoSize = true;
            label4.Font = new Font("Snap ITC", 25.8000011F, FontStyle.Bold, GraphicsUnit.Point, 0);
            label4.Location = new Point(59, 9);
            label4.Name = "label4";
            label4.Size = new Size(701, 57);
            label4.TabIndex = 7;
            label4.Text = "REGISTRO DE CREDITOS";
            // 
            // RegistroDeCreditos
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(label4);
            Controls.Add(label3);
            Controls.Add(listView1);
            Controls.Add(btnAgregar);
            Controls.Add(txtCreditos);
            Controls.Add(txtMateria);
            Controls.Add(label2);
            Controls.Add(label1);
            Name = "RegistroDeCreditos";
            Text = "RegistroDeCreditos";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Label label1;
        private Label label2;
        private TextBox txtMateria;
        private TextBox txtCreditos;
        private Button btnAgregar;
        private ListView listView1;
        private ColumnHeader columnHeader1;
        private ColumnHeader columnHeader2;
        private ColumnHeader columnHeader3;
        private Label label3;
        private Label label4;
    }
}