namespace Excepcion
{
    partial class ControlDeEquipaje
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
            txtName = new TextBox();
            txtPeso = new TextBox();
            label2 = new Label();
            label3 = new Label();
            listEquipaje = new ListView();
            btnAgregar = new Button();
            columnHeader1 = new ColumnHeader();
            columnHeader2 = new ColumnHeader();
            columnHeader3 = new ColumnHeader();
            SuspendLayout();
            // 
            // label1
            // 
            label1.AutoSize = true;
            label1.Font = new Font("Snap ITC", 18F, FontStyle.Bold, GraphicsUnit.Point, 0);
            label1.Location = new Point(12, 9);
            label1.Name = "label1";
            label1.Size = new Size(778, 39);
            label1.TabIndex = 0;
            label1.Text = "CONTROL DE EQUIPAJE DE PASAJEROS";
            // 
            // txtName
            // 
            txtName.Location = new Point(221, 143);
            txtName.Name = "txtName";
            txtName.Size = new Size(125, 27);
            txtName.TabIndex = 1;
            // 
            // txtPeso
            // 
            txtPeso.Location = new Point(221, 195);
            txtPeso.Name = "txtPeso";
            txtPeso.Size = new Size(125, 27);
            txtPeso.TabIndex = 2;
            // 
            // label2
            // 
            label2.AutoSize = true;
            label2.Location = new Point(113, 146);
            label2.Name = "label2";
            label2.Size = new Size(64, 20);
            label2.TabIndex = 3;
            label2.Text = "Nombre";
            // 
            // label3
            // 
            label3.AutoSize = true;
            label3.Location = new Point(113, 202);
            label3.Name = "label3";
            label3.Size = new Size(71, 20);
            label3.TabIndex = 4;
            label3.Text = "Peso (Kg)";
            // 
            // listEquipaje
            // 
            listEquipaje.Columns.AddRange(new ColumnHeader[] { columnHeader1, columnHeader2, columnHeader3 });
            listEquipaje.Location = new Point(412, 124);
            listEquipaje.Name = "listEquipaje";
            listEquipaje.Size = new Size(276, 144);
            listEquipaje.TabIndex = 5;
            listEquipaje.UseCompatibleStateImageBehavior = false;
            listEquipaje.View = View.Details;
            // 
            // btnAgregar
            // 
            btnAgregar.Location = new Point(471, 294);
            btnAgregar.Name = "btnAgregar";
            btnAgregar.Size = new Size(150, 29);
            btnAgregar.TabIndex = 6;
            btnAgregar.Text = "Agregar Equipaje";
            btnAgregar.UseVisualStyleBackColor = true;
            btnAgregar.Click += btnAgregar_Click;
            // 
            // columnHeader1
            // 
            columnHeader1.Text = "Pasajero";
            // 
            // columnHeader2
            // 
            columnHeader2.Text = "Peso";
            // 
            // columnHeader3
            // 
            columnHeader3.Text = "Estado";
            // 
            // ControlDeEquipaje
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnAgregar);
            Controls.Add(listEquipaje);
            Controls.Add(label3);
            Controls.Add(label2);
            Controls.Add(txtPeso);
            Controls.Add(txtName);
            Controls.Add(label1);
            Name = "ControlDeEquipaje";
            Text = "ControlDeEquipaje";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Label label1;
        private TextBox txtName;
        private TextBox txtPeso;
        private Label label2;
        private Label label3;
        private ListView listEquipaje;
        private Button btnAgregar;
        private ColumnHeader columnHeader1;
        private ColumnHeader columnHeader2;
        private ColumnHeader columnHeader3;
    }
}