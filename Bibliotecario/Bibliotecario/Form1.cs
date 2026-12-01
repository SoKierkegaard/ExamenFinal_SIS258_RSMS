using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Bibliotecario
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void label1_Click(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {
            bool matricula = verificarMatricula(textBox1.Text);
            String estudiante = nombreEstudiante(textBox2.Text);
            if ( matricula && estudiante!=null)
            {
                richTextBox1.Text = "La matricula existe y el estudiante es " + estudiante;
                textBox2.Text = estudiante;
            }
        }

        //SOAP
        bool verificarMatricula(String ru)
        {

            var cliente = new SrKardex.ServicioSoapClient();
            bool resultado = cliente.verificarMatricula(ru);
            cliente.Close();
            return resultado;
        }

        String nombreEstudiante(String ru)
        {
            var cliente = new SrKardex.ServicioSoapClient();
            String resultado = cliente.nombreEstudiante(ru);
            cliente.Close();
            return resultado;
        }
    }
}
