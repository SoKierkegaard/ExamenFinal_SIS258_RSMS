/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LAB205-10
 */
// El contrato (WSDL) escrito a mano. Si agregas una operacion, agregala en las 4 partes:
// 1) elementos en <types>   2) <message>   3) <portType>   4) <binding>
public class Wsdl {

    static String texto(String url) {
        return """
<?xml version="1.0" encoding="utf-8"?>
<wsdl:definitions
    xmlns:soap="http://schemas.xmlsoap.org/wsdl/soap/"
    xmlns:tns="http://tempuri.org/"
    xmlns:s="http://www.w3.org/2001/XMLSchema"
    xmlns:wsdl="http://schemas.xmlsoap.org/wsdl/"
    targetNamespace="http://tempuri.org/">

  <wsdl:types>
    <s:schema elementFormDefault="qualified"
              targetNamespace="http://tempuri.org/">

      <s:element name="verificarMatricula">
        <s:complexType>
          <s:sequence>
            <s:element name="ru" type="s:string"/>
          </s:sequence>
        </s:complexType>
      </s:element>

      <s:element name="verificarMatriculaResponse">
        <s:complexType>
          <s:sequence>
            <s:element name="verificarMatriculaResult"
                       type="s:boolean"/>
          </s:sequence>
        </s:complexType>
      </s:element>

      <!-- nombreEstudiante -->
      <s:element name="nombreEstudiante">
        <s:complexType>
          <s:sequence>
            <s:element name="ru" type="s:string"/>
          </s:sequence>
        </s:complexType>
      </s:element>

      <s:element name="nombreEstudianteResponse">
        <s:complexType>
          <s:sequence>
            <s:element name="nombreEstudianteResult"
                       type="s:string"/>
          </s:sequence>
        </s:complexType>
      </s:element>

    </s:schema>
  </wsdl:types>

  <!-- Mensajes -->
  <wsdl:message name="verificarMatriculaSoapIn">
    <wsdl:part name="parameters"
               element="tns:verificarMatricula"/>
  </wsdl:message>

  <wsdl:message name="verificarMatriculaSoapOut">
    <wsdl:part name="parameters"
               element="tns:verificarMatriculaResponse"/>
  </wsdl:message>

  <wsdl:message name="nombreEstudianteSoapIn">
    <wsdl:part name="parameters"
               element="tns:nombreEstudiante"/>
  </wsdl:message>

  <wsdl:message name="nombreEstudianteSoapOut">
    <wsdl:part name="parameters"
               element="tns:nombreEstudianteResponse"/>
  </wsdl:message>

  <!-- Contrato -->
  <wsdl:portType name="ServicioSoap">

    <wsdl:operation name="verificarMatricula">
      <wsdl:input message="tns:verificarMatriculaSoapIn"/>
      <wsdl:output message="tns:verificarMatriculaSoapOut"/>
    </wsdl:operation>

    <wsdl:operation name="nombreEstudiante">
      <wsdl:input message="tns:nombreEstudianteSoapIn"/>
      <wsdl:output message="tns:nombreEstudianteSoapOut"/>
    </wsdl:operation>

  </wsdl:portType>

  <!-- Binding -->
  <wsdl:binding name="ServicioSoap" type="tns:ServicioSoap">
    <soap:binding transport="http://schemas.xmlsoap.org/soap/http"/>

    <wsdl:operation name="verificarMatricula">
      <soap:operation
          soapAction="http://tempuri.org/verificarMatricula"
          style="document"/>
      <wsdl:input>
        <soap:body use="literal"/>
      </wsdl:input>
      <wsdl:output>
        <soap:body use="literal"/>
      </wsdl:output>
    </wsdl:operation>

    <wsdl:operation name="nombreEstudiante">
      <soap:operation
          soapAction="http://tempuri.org/nombreEstudiante"
          style="document"/>
      <wsdl:input>
        <soap:body use="literal"/>
      </wsdl:input>
      <wsdl:output>
        <soap:body use="literal"/>
      </wsdl:output>
    </wsdl:operation>

  </wsdl:binding>

  <wsdl:service name="Servicio">
    <wsdl:port name="ServicioSoap" binding="tns:ServicioSoap">
      <soap:address location="URL"/>
    </wsdl:port>
  </wsdl:service>

</wsdl:definitions>
""".replace("URL", url);
    }

}
