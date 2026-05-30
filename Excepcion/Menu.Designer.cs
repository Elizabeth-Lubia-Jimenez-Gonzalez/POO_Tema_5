namespace Excepcion
{
    partial class Menu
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
            button1 = new Button();
            button2 = new Button();
            button3 = new Button();
            button4 = new Button();
            label1 = new Label();
            btnControl = new Button();
            SuspendLayout();
            // 
            // button1
            // 
            button1.Location = new Point(81, 144);
            button1.Name = "button1";
            button1.Size = new Size(177, 29);
            button1.TabIndex = 0;
            button1.Text = "Registro de Estudiantes";
            button1.UseVisualStyleBackColor = true;
            button1.Click += button1_Click;
            // 
            // button2
            // 
            button2.Location = new Point(302, 144);
            button2.Name = "button2";
            button2.Size = new Size(187, 29);
            button2.TabIndex = 1;
            button2.Text = "Inventario de Productos";
            button2.UseVisualStyleBackColor = true;
            button2.Click += button2_Click;
            // 
            // button3
            // 
            button3.Location = new Point(535, 144);
            button3.Name = "button3";
            button3.Size = new Size(153, 29);
            button3.TabIndex = 2;
            button3.Text = "Venta de Boletos";
            button3.UseVisualStyleBackColor = true;
            button3.Click += button3_Click;
            // 
            // button4
            // 
            button4.Location = new Point(188, 257);
            button4.Name = "button4";
            button4.Size = new Size(164, 29);
            button4.TabIndex = 3;
            button4.Text = "Registro de Creditos";
            button4.UseVisualStyleBackColor = true;
            button4.Click += button4_Click;
            // 
            // label1
            // 
            label1.AutoSize = true;
            label1.Font = new Font("Showcard Gothic", 36F, FontStyle.Bold, GraphicsUnit.Point, 0);
            label1.Location = new Point(115, 20);
            label1.Name = "label1";
            label1.Size = new Size(590, 74);
            label1.TabIndex = 4;
            label1.Text = "Panel de Control";
            // 
            // btnControl
            // 
            btnControl.Location = new Point(433, 257);
            btnControl.Name = "btnControl";
            btnControl.Size = new Size(153, 29);
            btnControl.TabIndex = 5;
            btnControl.Text = "Control de Equipaje";
            btnControl.UseVisualStyleBackColor = true;
            btnControl.Click += btnControl_Click;
            // 
            // Menu
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnControl);
            Controls.Add(label1);
            Controls.Add(button4);
            Controls.Add(button3);
            Controls.Add(button2);
            Controls.Add(button1);
            Name = "Menu";
            Text = "Menu";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Button button1;
        private Button button2;
        private Button button3;
        private Button button4;
        private Label label1;
        private Button btnControl;
    }
}